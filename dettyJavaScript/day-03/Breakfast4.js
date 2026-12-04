function evenIndexPrintingFromASentence(sentence){
	let array = []
	let array2 = []
	let count = 0
	let collection = ""
	for (let word of sentence){
		if (word != " "){
			collection+=word
		}
		else{
			array[count] = collection
			collection = ""
			count++
		}
	}
	array[count] = collection
	count = 0
	for (let i = 0; i < array.length; i++){
		if (i%2 == 0){
			array2[count] = array[i]
			count++
		}
	}
	return array2		
}
function sumOfNumbersDivisibleBy5(){
	let total = 0
	for (let i =1; i <=100; i++){
		if (i%5 == 0){
			total+=i
		}
	}
	return total
}
function searchFunctionInAnArray(number, array){
	for (let i = 0; i < array.length; i++){
		if (array[i] == number){
			return "The given number is at index position "+i;
		}
	}
	return "-1"
}

console.log(evenIndexPrintingFromASentence("This is a special handcrafted sentence"))
console.log(sumOfNumbersDivisibleBy5())
console.log(searchFunctionInAnArray(13,[1,2,3,4,5,6,7,8,9,0]))