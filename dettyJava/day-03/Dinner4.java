public class Dinner4{
	public static int[] mergeArray(int[] array, int[] array2){
		int[] result = new int[array.length+array2.length];
		for (int i = 0 ; i < array.length; i++){
			result[i] = array[i];
		}
		for (int i = 0; i < array2.length; i++){
			result[array.length+i] = array2[i];
		}
		return result;
	}
	
	public static int[] sortArrays(int[] array){
		int[] copy = new int[array.length];
		boolean[] validifier = new boolean[array.length];
		int min = 0;
		int count = 0;
		int overallCounter = 0;
		while (count < array.length){
			min = Integer.MAX_VALUE;
			int minStore = 0;
			for (int i = 0; i < array.length; i++){
				if (min > array[i] && validifier[i] == false){
					min = array[i];
					minStore = i;
					
					
				}
			}
			validifier[minStore] = true;
			copy[count] = min;
			count++;
			overallCounter++;
		}
		return copy;
	}	
}
		