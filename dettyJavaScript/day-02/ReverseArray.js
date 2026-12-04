function reverse_array(array){
    let swap1 = 0
    let swap2 = 0
    let count = 0
    let inverse_count = array.length-1
    let tracker = 0
    let run_time = array.length
    while (tracker < run_time/2){
        swap1 = array[count]
        swap2 = array[inverse_count]
        array[count] = swap2
        array[inverse_count] = swap1
        inverse_count-=1
        count+=1
        tracker+=1
	}
    return array
}
		
		
		
		
		
		
console.log(reverse_array([2,2,3,4,5,6,7]))
