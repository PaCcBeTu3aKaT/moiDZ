def palindrom (chislo):
    stroka = str (chislo)
    return stroka == stroka[::-1]


chislo = int (input ("Введите число: "))
print (palindrom (chislo))
