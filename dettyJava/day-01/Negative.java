public class Negative{
	public static int negativeCounter(int[] array){
		int negativeNumberCounter = 0;
		for (int i = 0; i< array.length; i++){
			if (array[i] < 0){
				negativeNumberCounter++;
			}
		}
		return negativeNumberCounter;
	}
}