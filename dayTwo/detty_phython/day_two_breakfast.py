def relationship_check(first_petals, second_petals):
    state = False
    if(first_petals % 2 == 0 and second_petals % 2 == 0 or first_petals % 2 != 0 and second_petals % 2 != 0):
        state = True
    return state


timmys_petal = int(input('Enter number of petals on Timmys flower: '))
serah_petal = int(input('Enter number of petals on Sarahs flower: '))

if(relationship_check(timmys_petal, serah_petal)):
    print("Yes!!!, they are in love.")
else:
    print('Noooo, they are not in love!!!')
