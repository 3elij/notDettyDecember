function stringToArray(sentence){
	let array = []
	let i = 0
	let collection = ""
	let store = ""
	 for (let word of sentence){
		if (word != " "){
			collection+=word
		}
		else{
			array[i] = collection
			i++
			store = collection
			collection = ""
		}
	}
	array[i] = store
	return array
}
console.log(stringToArray("I love programming"))

			
			
			
	
		