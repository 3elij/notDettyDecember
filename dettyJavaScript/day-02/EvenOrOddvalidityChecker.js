function evenOrOddValidityChecker(...numbers){
	let array = []
	for (let i = 0; i < numbers.length; i++){
		if (numbers[i]%2 == 0){
			array[i] = true
		}
		else{
			array[i] = false
		}
	}
	return array
}
function lenghtInArray(...words){
	let array = []
	for (let i = 0; i < words.length; i++){
		array[i] = words[i].length
	}
	return array
}
console.log(evenOrOddValidityChecker(1,2,3,4,5,6,7,8,9,0,2,4,6,5,7,9))
console.log(lenghtInArray("dey", "play"))
	