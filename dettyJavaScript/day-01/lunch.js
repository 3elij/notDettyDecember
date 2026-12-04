user = Number(prompt("Input a number: "))
let c = []
let index = 0
for (let counter = 1;counter <= user; counter++){
	let prime_counter = 0
	for ( let counter1 = 2; counter1 < counter; counter1++){
		if (counter%counter1 == 0){
			prime_counter+=1
		}
	}
	if prime_counter == 0{
		c[index] = counter
		index++
	}
}
console.log(c)

let number = 8
userInput = Number(prompt("Input a number: "))
while (userInput != number){
    if (userInput > number){
        console.log("Too high")
	}
    else{
        console.log("Too low")
	}
    userInput = Number(prompt("Input a number: "))
}
console.log("Well done")
