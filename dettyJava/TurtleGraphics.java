import java.util.Scanner;
import java.util.Arrays;
public class TurtleGraphics{
    public static void main(String[] args){
		int[][] array = new int[20][20];
		int tRow = 0;
		int tCol = 0;
		Scanner input = new Scanner(System.in);
		boolean penDown = false;
		int direction = 0;
		instructions();
		while (true){
			
			System.out.print("Input a command: ");
			int user = input.nextInt();
			int user2 = input.nextInt();
			if (user == 9){
				break;
			}
			if (user == 1){
				penDown = false;
			}
			if (user == 2){
				penDown = true;
				array[tRow][tCol] = 1;
			}
			if (user == 3){
				direction++;
				if(direction > 3){
					direction = 0;
				}
			}
			if (user == 4){
				direction--;
				if(direction < 0){
					direction = 3;
				}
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
			if (user == 5){
				int steps = input.nextInt();
				for (int i = 0; i < steps; i++){
					if (direction == 0 && tCol < 19){
						tCol++;
					}
					else if (direction == 1 && tRow < 19){
						tRow++;
					}
					else if (direction == 2 && tCol > 0){
						tCol--;
					}
					else if (direction == 3 && tRow > 0){
						tRow--;
					}
					if (penDown == true){
						array[tRow][tCol] = 1;
					}
				}
			}
			if (user == 0){
				instructions();
			}	
		
		}
	}
	public static void instructions(){
		System.out.println("1 to put the Pen Up, 2 to put the pen Down, 3 to turn the turtle right, 4 to turn the turtle left");
		System.out.println("5 to move the turtle (Input the number of steps you want to move after the comma, 6 to display the array)");
		System.out.println("9 to exit, 0 to view this menu");
	}
}
