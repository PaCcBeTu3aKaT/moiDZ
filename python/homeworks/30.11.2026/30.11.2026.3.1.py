chislo = int (input ("Введите число x: "))
stepen = int (input ("Введите степень y: "))
rezultat = 1

if chislo == 0 and stepen < 0:
    print ("Ноль нельзя возвести в отрицательную степень")
else:
    for i in range (abs (stepen)):
        rezultat *= chislo

    if stepen < 0:
        rezultat = 1 / rezultat

    print (rezultat)
