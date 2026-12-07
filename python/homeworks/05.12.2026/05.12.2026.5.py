def summa (nachalo, konec):
    if nachalo > konec:
        nachalo, konec = konec, nachalo

    rezultat = 0

    for chislo in range (nachalo, konec + 1):
        rezultat += chislo

    return rezultat


nachalo = int (input ("Введите начало диапазона: "))
konec = int (input ("Введите конец диапазона: "))
print (summa (nachalo, konec))
