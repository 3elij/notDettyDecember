import java.util.Arrays;
public class ArrayMadness{
	public static boolean[] isEvenOrOdd(int...numbers){
		boolean[] array = new boolean[numbers.length];
		for (int i = 0; i < numbers.length; i++){
			if (numbers[i]%2 == 0){
				array[i] = true;
			}
			else{
				array[i] = false;
			}
		}
		return array;
	}
	public static int[] lengthInArray(String...words){
		int[] array = new int[words.length];
		for (int i = 0; i < words.length; i++){
			array[i] = words[i].length();
		}
		return array;
	}
	
	
	public static void main(String[] args){
		System.out.println(Arrays.toString(isEvenOrOdd(1,2,3,4,5,6,7,8,9,0)));
		System.out.print(Arrays.toString(lengthInArray("dey","play")));
	}
}
		
		