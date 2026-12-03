def negativeCounter(array):
	negativeNumberCounter = 0
	for i in range(0,len(array)):
		if (array[i] < 0):
			negativeNumberCounter+=1
		
	return negativeNumberCounter
