import java.util.Arrays;
public class Breakfast4{	
	public static String[] evenIndexArray(String sentence){
		String[] array1 = new String[100];
		String[] array2 = new String[50];
		String collection = "";
		int counter = 0;
		for (int i = 0; i < sentence.length(); i++){
			if (sentence.charAt(i) != ' '){
				collection+=sentence.charAt(i);
			}
			else{
				array1[counter] = collection;
				collection = "";
				counter++;
			}
		}
		array1[counter] = collection;
		counter = 0;
		 for (int i = 0; i< array1.length; i++){
			if (i%2 == 0 && array[i] != null){
				array2[counter] = array1[i];
				counter++;
			}
		 }
		String[] trimmed = new String[counter];
		for (int i = 0; i < counter; i++){
			trimmed[i] = array2[i];
		}
		return trimmed;
	}
	public static int sumOfNumbersDivisibleBy5(){
		int total = 0;
		for (int i = 1; i <= 100; i++){
			if (i%5 == 0){
				total+=i;
			}
		}
		return total;
	}
	public static String arraySearchMethod(int number, int[] array){
		for (int i = 0; i < array.length; i++){
			if (array[i] == number){
				return "The given number is at index position "+i;
			}
		}
		return "-1";
	}
	
	public static void main(String[] args){
		int[] array = {1,2,3,4,5,6,7,8,9};
		System.out.print(arraySearchMethod(3, array));
	}
}
		