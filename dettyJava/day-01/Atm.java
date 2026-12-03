import java.util.Scanner;

public class Atm {
    // static so the static methods below can use them
    private static double balance = 1000;
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.print("1 to withdraw or add money, 2 to check balance, 0 to quit: ");
            int user = input.nextInt();

            switch (user) {
                case 1:
                    balanceChanger();
                    break;
                case 2:
                    balanceDisplay();
                    break;
                case 0:
                    System.out.println("Goodbye");
                    return;          // ends main, so the program stops
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    public static void balanceChanger() {
        while (true) {
            System.out.print("How much money are you adding (negative to withdraw): $");
            double adder = input.nextDouble();

            if (adder > 0) {
                balance += adder;
                System.out.printf("You have added $%.2f%n", adder);
            } else if (adder < 0) {
                if (-adder <= balance) {
                    balance += adder;
                    System.out.printf("You have withdrawn $%.2f%n", -adder);
                } else {
                    System.out.println("You don't have enough");
                }
            } else {
                System.out.println("Invalid input");
            }

            System.out.print("Input 0 to exit. Input 1 to continue: ");
            int choice = input.nextInt();
            if (choice == 0) {
                break;
            }
        }
    }

    public static void balanceDisplay() {
        System.out.printf("You have $%.2f left%n", balance);
    }
}
