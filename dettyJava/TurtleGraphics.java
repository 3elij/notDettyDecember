import java.util.Scanner;
import java.util.Arrays;
public class TurtleGraphics{
    public static void main(String[] args){
		int[][] array = new int[20][20];
		
		while (true){
			Scanner input = new Scanner(System.in);
			int user = input.nextInt();
			if (user == 9){
				break;
			}
			if (user == 6){
				for (int row = 0; row < array.length; row++) {
					for (int col = 0; col < array[row].length; col++) {
						if (array[row][col] == 1) {
							System.out.print("* ");
						}				
						else {
							System.out.print("  ");
						}
					}
					System.out.println(); 
				}
			
			}
			
			
		}
	}
}