def even_or_odd_validity_checker(collection):
	array = []
	for counter in collection:
		if counter%2 == 0:
			array.append(True)
		else:
			array.append(False)
	return array

print(even_or_odd_validity_checker([1,2,3,4,5,6,7,8,9,0,12,13,14,15]))
			
def length_of_strings(collection):
    array =[]
    for value in collection:
        if len(value) != 0:
            array.append(len(value))
    return array
    
print(length_of_strings(["dey","play"]))
   
        
       