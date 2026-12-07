def nechetnye (nachalo, konec):
    if nachalo > konec:
        nachalo, konec = konec, nachalo

    for chislo in range (nachalo, konec + 1):
        if chislo % 2 != 0:
            print (chislo)


nachalo = int (input ("Введите первое число: "))
konec = int (input ("Введите второе число: "))
nechetnye (nachalo, konec)
