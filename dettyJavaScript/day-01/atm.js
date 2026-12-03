let balance = 1000
function balance_changer(){
	let choice = 0
    while (true){
        let adder = Number(prompt("How much money are you adding to your balance(Input a negative value to withdraw){ $"))
        if (adder > 0.0){
            balance+=adder
            choice = prompt("Input 0 to exit. Input 1 to continue: ")
			if (choice == 0){
					break
				}
		}
        else if (adder < 0.0){
            if (-(adder) < balance){
                balance+=adder
                console.log(`You have withdrawn ${-adder}`)
                choice = prompt("Input 0 to exit. Input 1 to continue: ")
				if (choice == 0){
					break
				}
			}
            else{
                console.log("You dont have enough")
                choice = prompt("Input 0 to exit. Input 1 to continue: ")
				if (choice == 0){
					break
				}
			}
		}
        else{
            console.log("Invalid input")
            choice = prompt("Input 0 to exit. Input 1 to continue:")
            if (choice == 0){
                break
			}
		}
	}
}

		
	
function balance_display(){
	let choice = 0
    while true{
        console.log(`You have ${balance} left`)
        choice = prompt("Input 0 to exit. Input 1 to continue: ")
        if (choice == 0){
            break
user = prompt("1 to withraw money or add money. 2 to check balance: ")
switch (user){
    case 1:
        balance_changer()
    case 2:
        balance_display()
}
