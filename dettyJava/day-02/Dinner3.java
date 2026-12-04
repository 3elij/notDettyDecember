public class Dinner3
	public static int[] reverseArray(int[] array{
		int swap1 = 0;
		int swap2 = 0;
		int count = 0;
		int inverseCount = array.length-1;
		int tracker = 0;
		int run_time = array.length;
		while (tracker < run_time/2){
			swap1 = array[count];
			swap2 = array[inverseCount];
			array[count] = swap2;
			array[inverse_count] = swap1;
			inverse_count-=1;
			count+=1;
			tracker+=1;
		}
		return array;
	}
			
	public static long[] fibonacci(){
		long current = 1;
		long previous = 1;
		long[] c = new long[92]
		c[0] = 1;
		c[1] = 1;
		for (int i =2; i<= 91; i++){
			long next = current+previous;
			previous = current;
			current = next;
			c[i] = current;
		}
		return c;
}
	
