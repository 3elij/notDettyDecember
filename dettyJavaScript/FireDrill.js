const prompt = require("prompt-sync")();
const numbers = []

counter = 0

let userInput;

while (userInput != 22  ){
	userInput = prompt("Input a value(22 to exit): ")
	if (isNaN(userInput)||userInput == ""){
		console.log("Invalid input");
	}
	else if (userInput == 22){
		continue;
	}
	else{
		numbers[counter] = userInput
		counter++
		
		
		
	}
}
console.log("Number      Stars");
for (let i = 0; i <= counter-1; i++){
	console.log(numbers[i]+": ");
	for (let j = 1; j <= numbers[i]; j++){
		console.log("        *");
	}
	console.log();
}