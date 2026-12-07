function joinTwoArraysTogether(array1, array2){
	let result = []
	for (int i = 0 ; i < array1.length; i++){
			result[i] = array1[i];
		for (int i = 0; i < array2.length; i++){
			result[array.length+i] = array2[i];
		}
	}
		return result
}

function sortThroughArrays(arrayInput){
	let numberHolder = arrayInput.length
	const copy = []
	let numbers = [...arrayInput]
	let finalValue = 1
	let min = Infinity
	let overallCounter = 0
	while (overallCounter < numberHolder){
		for (let index = 0; index < numbers.length; index++){
			if (min > numbers[index]){
				min = numbers[index]
				
			}
		}
		copy[overallCounter] = min
		let position = numbers.indexOf(min)
		numbers.splice(position,1)
		overallCounter++
		min = Infinity
	}
}
	
