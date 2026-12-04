function removeDuplicateIn(array){
    let uniqueArray = []
	let count = 0
	let counter = 0
	for(element1 of array){
		counter = 0
		for (element2 of array){
			if (element1 == element2 ){
				counter++
			}
		}
		if (counter == 1 || counter ==2){
			uniqueArray[count] = element1
			count++
		}
	}
	return uniqueArray
}
console.log(removeDuplicateIn([1,2,3,4,4,4,5,6]))