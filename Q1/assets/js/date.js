const date = {}

/**
 * Check whether the stated year is a leap year.
 * 
 * The bitwise operator is found in the link below.
 * 
 * @param {number} year The year to verify
 * @returns {boolean} True if the year is a leap year, false otherwise
 */
date.isLeapYear = function(year){
  if(year % 4 == 0){
		if(year % 100 == 0){
			return year % 400 == 0
		}

		return true
	}

	return false
}

/**
 * Check whether the given date is valid.
 * 
 * @param {number} year The year input
 * @param {number} month The month input (1-12)
 * @param {number} day The day input (1-31)
 * @returns {boolean} True if the date is valid, false otherwise
 */
date.isValidDate = function(year, month, day){
  return (
    month >= 1 && month <= 12 && 
    day >= 1 && day <= this.getDaysInMonth(year, month) && 
    year >= 0
  )
}

/**
 * Get the total number of days in a month.
 * 
 * @param {number} year The year input
 * @param {number} month The month input (1-12)
 * @returns {number} The number of days in the month
 */
date.getDaysInMonth = function(year, month){
  return 28 + (
    month === 2 ? this.isLeapYear(year) :
    ((month + Math.floor(month / 7)) % 2 ? 3 : 2)
  )
}

/**
 * Parse a date integer into its date components.
 * @param {*} number The date integer to parse 
 */
date.parseDateInt = function(number){
  number /= 1000

  const date = {
    seconds: Math.floor(number % 60),
    minutes : Math.floor(number / 60 % 60),
    hours : Math.floor(number / 3600 % 24),
    year : 1970,
    month : 0,
    date : 0
  }

  let days = Math.floor(number / (24 * 60 * 60))

  while(days > 0){
    const is_leap_year = this.isLeapYear(date.year)
    const days_in_year = 365 + is_leap_year

    if(days - days_in_year > 0){
      days -= days_in_year
      date.year += 1

      continue
    }

    for(let month = 1; month <= 12; month++){
      const days_in_month = this.getDaysInMonth(date.year, month)

      if(days - days_in_month > 0){
        days -= days_in_month
        continue
      }

      date.month = month
      date.date = days + 1
      days = 0
      break
    }
  }

  return date
}

/**
 * The user-defined global object for utility functions.
 * This enables access to utility functions across different modules.
 * 
 * @link https://developer.mozilla.org/en-US/docs/Web/JavaScript/Reference/Global_Objects/globalThis
 */
globalThis.date = date