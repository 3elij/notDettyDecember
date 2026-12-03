function secondLargest(array){
	let max = 0;
	let secondLargest = 0;
	for (let i = 0; i < array.length; i++){
		if (max < array[i]){
			secondLargest = max;
			max = array[i];
		}
		else if (secondLargest < array[i] && array[i] != max){
			secondLargest = array[i];
		}
	}
	return secondLargest;
}

