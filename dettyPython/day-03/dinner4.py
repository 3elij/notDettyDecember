def add_two_arrays_together(list1,list2):
    final = list1+list2
    return final

def sort_through_array(list):
	replica = []
	copy = []
	for n in list:
		copy.append(n)
	print(copy)
	for counter in range(len(copy)):
		min = 10000
		for i, elements in enumerate(copy):
			if min > elements:
				min = elements
		replica.append(min)
		
		copy.remove(min)
	return replica
print(sort_through_array([1,3,2,4,5,3]))