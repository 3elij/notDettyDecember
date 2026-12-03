public class Overloaded{
	public static int secondLargest(int[] array){
		int max = 0;
		int secondLargest = 0;
		for (int i = 0; i < array.length; i++){
			if (max < array[i]){
				secondLargest = max;
				max = array[i];
			}
			else if (secondLargest < array[i] && array[i] != max){
				secondLargest = array[i];
			}
		}
		return secondLargest;
	}
	public static double secondLargest(double[] array){
		double max = 0;
		double secondLargest = 0;
		for (int i = 0; i < array.length; i++){
			if (max < array[i]){
				secondLargest = max;
				max = array[i];
			}
			else if (secondLargest < array[i] && array[i] != max){
				secondLargest = array[i];
			}
		}
		return secondLargest;
	}
}