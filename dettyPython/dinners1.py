import math
def pizzaChecker(guests, pizza):
	pizza = pizza.lower()
	slices = 0
	price = 0
	boxes = 0
	match (pizza):
		case "sapa size":
			slices = 4
			boxes = math.ceil(guests/slices)
			price = 2500*boxes
			
		case "small money":
			slices = 6
			boxes = math.ceil(guests/slices)
			price = 2900*boxes
			
		case "big boys":
			slices = 8
			boxes = math.ceil(guests/slices)
			price = 4000*boxes
			
		case "odogwu":
			slices = 12
			boxes = math.ceil(guests/slices)
			price = 5200*boxes
			
		case_ :
			print("That pizza size doesn't exist")
			return
	
	print(f"Number of boxes to buy = {boxes} boxes")
	print(f"Number of left over slices after serving = {(boxes*slices)-guests} slices")
	print(f"Price = {price}")
	return
