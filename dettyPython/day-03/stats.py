def modeFinder(array):
	max = 0
	newArray = [0]*300
	if len(array) == 0:
		return -1
		
	for i in array:
		newArray[i]+=1
	
	for i in newArray:
		if max < i:
			max = i;
		
	
	for i,count in enumerate(newArray):
		if (max == count):
			return i;
		
	
	return -1;

	
