import java.util.Arrays;
public class Lunch3{
	public static int[] removeDuplicateIn(int[] array){
		int[] uniqueArray = new int[array.length];
		int count = 0;
		for (int i = 0; i < array.length; i++){
			int counter = 0;
			for (int j = 0; j < array.length; j++){
				if (array[i] == uniqueArray[j]){
					counter++;
				}
			}
			if (counter == 0){
				uniqueArray[count] = array[i];
				count++;
			}
		}
		return uniqueArray;
	}
	public static void main(String[] args){
		int[] array = {1,2,2,3,4,5,6,7};
		for (int i = 0; i < removeDuplicateIn(array).length; i++){
			System.out.print(removeDuplicateIn(array)[i]);
		}
		
	}
}
			
			
			
			
			
			