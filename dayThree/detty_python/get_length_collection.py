def get_length_collection(words):
	name = []
	for word in words:
		name.append(len(word))
	return name
print(get_length_collection(['Apple','Basket','Sand']))