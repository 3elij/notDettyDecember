import java.util.Arrays;
public class Statistics{
	public static int modeFinder(int[] array){
		// int count = 0;
		int max = 0;
		int[] newArray = new int[300];
		for (int i = 0; i < array.length; i++){
			// for (int j =0; j < array.length; j++){
				// if (array[i] == array[j] && newArray[array[i]] == 0){
					// count++;
				// }
			// }
			newArray[array[i]]++;
			// if (newArray[array[i]] == 0){
				// newArray[array[i]] = count;
			// }
			// count = 0;
		}
		for (int i = 0; i < newArray.length; i++){
			if (max < newArray[i]){
				max = newArray[i];
			}
		}
		for (int i = 0; i < newArray.length; i++){
			if (max == newArray[i]){
				return i;
			}
		}
		return -1;
	}
	
}