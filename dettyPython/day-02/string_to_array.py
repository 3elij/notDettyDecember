def string_to_array(sentence):
    array = []
    collection = ""
    store = ""
    for word in sentence:
        if word in "abcdefghijklmnopqrstuvwxyz" or word in "ABCDEFGHIJKLMNOPQRSTUVWXYZ":
            collection+=word
        else:
            array.append(collection)
            
            collection = ""
    array.append(collection)        
    return array

print(string_to_array("I love programming very much"))
    