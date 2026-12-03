function negativeCounter(array){
	let negativeNumberCounter = 0;
	for (let i = 0; i< array.length; i++){
		if (array[i] < 0){
			negativeNumberCounter++;
		}
	}
	return negativeNumberCounter;
}