def schastlivoe (chislo):
    if chislo < 100000 or chislo > 999999:
        return False

    stroka = str (chislo)
    pervaya = 0
    vtoraya = 0

    for i in range (3):
        pervaya += int (stroka[i])
        vtoraya += int (stroka[i + 3])

    return pervaya == vtoraya


chislo = int (input ("Введите шестизначное число: "))
print (schastlivoe (chislo))
