function pizzaChecker(guests, pizza){
	pizza = pizza.toLowerCase();
	let slices = 0;
	let price = 0;
	let boxes;
	switch (pizza){
		case "sapa size":
			slices = 4;
			boxes = Math.ceil(guests/slices);
			price = 2500*boxes;
			break;
		case "small money":
			slices = 6;
			boxes = Math.ceil(guests/slices);
			price = 2900*boxes;
			break;
		case "big boys":
			slices = 8;
			boxes = Math.ceil(guests/slices);
			price = 4000*boxes;
			break;
		case "odogwu":
			slices = 12;
			boxes = Math.ceil(guests/slices);
			price = 5200*boxes;
			break;
		default :
			console.log("That pizza size doesn't exist");
			return;
	}
	console.log(`Number of boxes to buy = ${boxes} boxes`);
	console.log(`Number of left over slices after serving = ${(boxes*slices)-guests} slices`);
	console.log(`Price = ${price}`);
	return;
}