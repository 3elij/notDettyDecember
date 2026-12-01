public class Dinners1{
	public static int pizzaChecker(double guests, String pizza){
		pizza = pizza.toLowerCase;
		int slices = 0;
		int price = 0;
		double boxes;
		switch (pizza){
			case "sapa size":
				slices = 4;
				boxes = (int)Math.ceil(guests/slices);
				price = 2500*boxes;
				break;
			case "small money":
				slices = 6;
				boxes = (int)Math.ceil(guests/slices);
				price = 2900*boxes;
				break;
			case "big boys":
				slices = 8;
				boxes = (int)Math.ceil(guests/slices);
				price = 4000*boxes;
				break;
			case "odogwu":
				slices = 12;
				boxes = (int)Math.ceil(guests/slices);
				price = 5200*boxes;
				break;
		}
		System.out.printf("Number of boxes to buy = %d boxes", boxes);
		System.out.printf("Number of left over slices after serving = %d slices", (boxes*slices)-guests);
		System.out.printf("Price = %d", price);
	}
}