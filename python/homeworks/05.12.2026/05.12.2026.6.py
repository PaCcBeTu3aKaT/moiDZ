def prostoe (chislo):
    if chislo < 2:
        return False

    delitel = 2

    while delitel * delitel <= chislo:
        if chislo % delitel == 0:
            return False
        delitel += 1

    return True


chislo = int (input ("Введите число: "))
print (prostoe (chislo))
