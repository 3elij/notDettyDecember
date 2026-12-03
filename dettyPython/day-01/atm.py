balance = 1000
def balance_changer():
    global balance
    while True:
        adder = int(input("How much money are you adding to your balance(Input a negative value to withdraw): $"))
        if adder > 0.0:
            balance+=adder
            choice = int(input("Input 0 to exit. Input 1 to continue: "))
        elif adder < 0.0:
            if -(adder) < balance:
                balance+=adder
                print(f"You have withdrawn ${adder}")
                choice = int(input("Input 0 to exit. Input 1 to continue: "))
            else:
                print("You dont have enough")
                choice = int(input("Input 0 to exit. Input 1 to continue: "))
            if choice == 0:
                break
        else:
            print("Invalid input")
            choice = int(input("Input 0 to exit. Input 1 to continue: "))
            if choice == 0:
                break
def balance_display():
    global balance
    while True:
        print(f"You have ${balance} left")
        choice = int(input("Input 0 to exit. Input 1 to continue: "))
        if choice == 0:
            break
user = int(input("1 to withraw money or add money. 2 to check balance"))
match (user):
    case 1:
        balance_changer()
    case 2: 
        balance_display()
