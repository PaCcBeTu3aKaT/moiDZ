def kvadrat (storona, simvol, zapolnenie):
    for stroka in range (storona):
        for stolbec in range (storona):
            if zapolnenie or stroka == 0 or stroka == storona - 1 or stolbec == 0 or stolbec == storona - 1:
                print (simvol, end="")
            else:
                print (" ", end="")
        print ()


storona = int (input ("Введите длину стороны: "))
simvol = input ("Введите символ: ")
zapolnenie = input ("Заполненный квадрат? (да/нет): ") == "да"
kvadrat (storona, simvol, zapolnenie)
