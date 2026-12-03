import java.util.Scanner;
import java.util.Arrays;
public class Lunch{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Input a number: ");
		int user = input.nextInt();
		int[] array = new int[100];
		int index = 0;
		for (int counter = 1;counter <= user; counter++){
			int primeCounter = 0;
			for (int counter1 = 2; counter1 < counter; counter1++){
				if (counter%counter1 == 0){
					primeCounter+=1;
				}	
			}
			if primeCounter == 0{
				c[index] = counter;
				index++;
			}
		}
		System.out.print(ArraystoString(c));
		
		int number = 8;
		System.out.print("Input a number: ");
		int userInput = input.nextInt();
		while (userInput != number){
			if (userInput > number){
				System.out.println("Too high")
			}
			else{
				System.out.println("Too low")
			}
			System.out.print("Input a number: ");
			userInput = input.nextInt();	
		}
		System.out.println("Well done")
	}
}
