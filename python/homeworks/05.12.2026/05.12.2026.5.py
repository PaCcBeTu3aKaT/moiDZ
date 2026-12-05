def proizvedenie (nachalo, konec):
    if nachalo > konec:
        nachalo, konec = konec, nachalo

    rezultat = 1

    for chislo in range (nachalo, konec + 1):
        rezultat *= chislo

    return rezultat


nachalo = int (input ("Введите начало диапазона: "))
konec = int (input ("Введите конец диапазона: "))
print (proizvedenie (nachalo, konec))
