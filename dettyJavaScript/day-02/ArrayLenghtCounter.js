function stringToArrayCounter(sentence){
	let array = []
	let i = 0
	let collection = ""
	 for (let word of sentence){
		if (word != " "){
			collection+=word
		}
		else{
			array[i] = collection
			i++
			
			collection = ""
		}
	}
	array[i] = collection
	let counter = 0
	for (let element of collection){
		if (element.length > 5){
			counter++
		}
	return counter
}
console.log(stringToArray("I love programming"))

			
			
			
	
		