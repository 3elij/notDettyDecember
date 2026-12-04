def removeDuplicateIn(array):
    unique_array = []
    for element1 in array:
        for element2 in array:
            if element1 != element2 and element not in unique_array:
                unique_array.append(element1)
    return unique_array

print(removeDuplicateIn([1,2,2,3,3,4,2,5]))



			