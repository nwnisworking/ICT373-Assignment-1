const validate = {}

/**
 * Validates name input field.
 */
validate.name = function(){
  const regex = /^[a-z\'\-\ ]+$/gi
  const error_message = this.nextElementSibling

  if(!regex.test(this.value)){
    error_message.textContent = "Name can only contain letters, spaces, apostrophes and hyphens."
    this.focus()

    return false
  }
  else{
    error_message.textContent = ""
  }

  return true
}

/**
 * Validates phone number input field based on selected region code.
 * @param {Array<HTMLElement>} element 
 */
validate.phone = function(element){
  const [region_code, phone_number] = element
  const regex = /^[0-9\ ]+$/
  const error_message = phone_number.nextElementSibling
  const format = {
    maxLength : null,
    minLength : null,
    placeholder : "",
    regionCode : ""
  }

  switch(region_code.value){
    case "+971": 
      format.regionCode = "+971"
      format.maxLength = 9
      format.minLength = 9
      format.placeholder = "50 123 4567"
      break
    case "+61":
      format.regionCode = "+61"
      format.maxLength = 9
      format.minLength = 9
      format.placeholder = "4 1234 5678"
      break
    case "+60":
      format.regionCode = "+60"
      format.maxLength = 10
      format.minLength = 9
      format.placeholder = "1 2345 6789"
      break
    case "+65":
      format.regionCode = "+65"
      format.maxLength = 8
      format.minLength = 8
      format.placeholder = "8123 4567"
      break
  }

  if(this === region_code){
    phone_number.value = ""
    error_message.textContent = ""
    phone_number.placeholder = format.placeholder
    return true
  }

  const value = phone_number.value.replace(/\s+/g, '')

  if(!regex.test(value)){
    error_message.textContent = `Phone number can only contain numbers and spaces for region code ${format.regionCode}.`
    this.focus()

    return false
  }
  else if(value.length < format.minLength || value.length > format.maxLength){
    if(format.minLength === format.maxLength){
      error_message.textContent = `Phone number must be exactly ${format.minLength} digits for region code ${format.regionCode}.`
    }
    else{
      error_message.textContent = `Phone number must be between ${format.minLength} and ${format.maxLength} digits for region code ${format.regionCode}.`
    }

    this.focus()

    return false
  }
  else{
    error_message.textContent = ""
  }

  return true
}

validate.birthday = function(element){
  const [day, month, year] = element
  const error_message = year.nextElementSibling
  const regex = /^\d+$/

  for(const el of element){
    if(el.value.length > 0 && !regex.test(el.value)){
      error_message.textContent = `${el.name} is invalid.`
      return false
    }
  }

  const d = parseInt(day.value, 10)
  const m = parseInt(month.value, 10)
  const y = parseInt(year.value, 10)

  const time_origin = date.parseDateInt(performance.timeOrigin)
  const dy = time_origin.year - y
  const dm = time_origin.month - m
  const dd = time_origin.date - d
  const is_past = dy > 0 || 
  (dy === 0 && dm > 0) ||
  (dy === 0 && dm === 0 && dd > 0)

  if(!isNaN(m) && (m < 1 || m > 12)){
    error_message.textContent = "Please enter a valid month."

    return false
  }

  if(!isNaN(y) && !isNaN(m) && (d < 1 || d > date.getDaysInMonth(y, m))){
    error_message.textContent = "Please enter a valid date."
  
    return false
  }

  if(!is_past){
    error_message.textContent = 'Please enter a valid date of birth in the past.'

    return false
  }

  error_message.textContent = ""

  return true
}

globalThis.validate = validate