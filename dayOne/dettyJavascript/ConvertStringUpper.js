
function toUpperCase(sentence){

   newsentence = sentence.toUpperCase();
    return newsentence
    
}

const prompt = require ("prompt-sync")();
sentence = prompt("Enter a Word or Sentence in lowercase: ");
console.log(toUpperCase(sentence));



