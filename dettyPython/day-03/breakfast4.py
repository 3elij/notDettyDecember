def evenIndexPrintingFromASentence(sentence):
	array = []
	collection = ""
	for word in sentence:
        if word in "abcdefghijklmnopqrstuvwxyz" or word in "ABCDEFGHIJKLMNOPQRSTUVWXYZ":
            collection+=word
        else:
            array.append(collection)            
            collection = ""
    array.append(collection)
	count = 0
	array[::2]
    return array
		

def sumOfNumbersDivisibleBy5():
	total = 0
	for counter in range(1,101):
		if (counter%5 == 0):
			total+=counter
		
	
	return total

def searchdefInAnArray(number, array):
	for i, elements in enumerate(array):
		if elements == number:
			return "The given number is at index position "+i;
		
	
	return "-1"


print(evenIndexPrintingFromASentence("This is a special handcrafted sentence"))
print(sumOfNumbersDivisibleBy5())
print(searchdefInAnArray(13,[1,2,3,4,5,6,7,8,9,0]))