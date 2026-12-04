def reverse_array(array):
    swap1 = 0
    swap2 = 0
    count = 0
    inverse_count = -1
    tracker = 0
    run_time = len(array)
    while (tracker < run_time/2):
        swap1 = array[count]
        swap2 = array[inverse_count]
        array[count] = swap2
        array[inverse_count] = swap1	
        inverse_count-=1
        count+=1
        tracker+=1
    return array
		
		
		
		
		
		
print(reverse_array([2,2,3,4,5,6,7]))
