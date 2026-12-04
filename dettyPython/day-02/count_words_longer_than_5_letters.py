def string_to_array(sentence):
    array = []
    collection = ""
    store = ""
	count = 0
    for word in sentence:
        if word in "abcdefghijklmnopqrstuvwxyz" or word in "ABCDEFGHIJKLMNOPQRSTUVWXYZ":
            collection+=word
        else:
            array.append(collection)
            
            collection = ""
    array.append(collection)        
    for element in array:
		if len(element) > 5:
			count++
	return count
		

print(string_to_array("I love programming very much"))
    