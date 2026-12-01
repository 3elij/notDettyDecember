public class Dinner1{
	public static int salary(int success){
		int pay = 0;
		if (success >= 70){
			pay = 5000+(success*500);
		}
		else if (success >= 60){
			pay = 5000+(success*250);
		}
		else if (success >= 50){
			pay = 5000+(success*200);
		}
		else if (success >=0){
			pay = 5000+(success*160);
		}
		else{
			print("Invalid");
		}
		return pay;
	}
}