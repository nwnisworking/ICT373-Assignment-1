const $ = document.querySelector.bind(document)
const fields = [
  { element : $('#name'), validator : validate.name },
  { element : [$('#region-code'), $('#phone')], validator : validate.phone },
  { element : [$('#day'), $('#month'), $('#year')], validator : validate.birthday },
  { element : $('#pastime'), validator : ()=>true }
]

// Attach validators to input events for real-time validation
for(const field of fields){
  const { element, validator } = field

  if(validator === undefined) continue

  if(Array.isArray(element)){
    for(const el of element){
      el.oninput = validator.bind(el, element)
    }
  }
  else{
    element.oninput = validator.bind(element, element)
  }
}

$('form').onsubmit = function(e){
  e.preventDefault()
  const { elements } = this

  for(const element of elements){
    // Skip the submit button
    if(element == e.submitter || element.name === 'region-code') continue

    // We can reuse the oninput validators for submission validation
    if(!element.oninput?.call(element)){
      return
    }
  }

  e.submitter.disabled = true
  e.submitter.value = 'Submitting...'
  
  // Simulate form submission delay
  setTimeout(this.submit.bind(this), 1000)
}