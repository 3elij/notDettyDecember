def secondLargest(array)
	largest = 0;
	secondLargest = 0;
	for i in range(0,len(array)):
		if largest < array[i]:
			secondLargest = largest
			largest = array[i]
		
		elif secondLargest < array[i] and array[i] != largest:
			secondLargest = array[i]
		
	
	return secondLargest;


