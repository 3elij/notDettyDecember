def percentage_successful(success):
	if success >= 70:
		pay = 5000+(success*500)
	elif success >= 60:
		pay = 5000+(success*250)
	elif success >= 50:
		pay = 5000+(success*200)
	elif success >=0:
		pay = 5000+(success*160)
	else:
		print("Invalid")
	return pay

print(percentage_successful(80))