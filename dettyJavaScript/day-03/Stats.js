	function modeFinder(array){
		let max = 0;
		let newArray = new Array(300).fill(0)
		
		for (let i of array){
			newArray[i]++;
		}
		for (let i = 0; i < newArray.length; i++){
			if (max < newArray[i]){
				max = newArray[i];
			}
		}
		for (let i = 0; i < newArray.length; i++){
			if (max == newArray[i]){
				return i;
			}
		}
		return -1;
	}
	
