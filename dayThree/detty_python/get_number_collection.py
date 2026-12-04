def get_number_collection(numbers):
	digit = []
	for number in numbers :
		if number % 2 == 0 :
			digit.append("True")
		else:
			digit.append("False")
	return digit
print(get_number_collection([1,2,3,4,5,6,7,8,9]))