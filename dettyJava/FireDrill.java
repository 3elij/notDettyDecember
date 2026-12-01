import java.util.Scanner;
import java.util.Arrays;
public class FireDrill{
		public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		int[] array = new int[100];
		int counter = 0;
		while(true){
			System.out.print("Input a number between 1 and 15 (Input 22 to stop): ");
			int number = input.nextInt();
			if (number > 1 && number < 16){
				array[counter] = number;
				counter++;
			}
			else if (number == 22){
				break;
			}
		}
		System.out.println("Only numbers between 1 and 15 have been collected");
		System.out.printf("%s%10s%n", "Number", "Stars");
		for (int i = 0; i <= counter-1; i++){
			System.out.printf("%6d: ",array[i]);
			System.out.print("   ");
			for (int j = 1; j <= array[i]; j++){
				System.out.printf("*");
			}
			System.out.println();
		}
	}
}
		
		