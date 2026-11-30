def indeks_minimuma (spisok):
    return spisok.index (min (spisok))


spisok = list (map (int, input ("Введите числа через пробел: ").split ()))
print (indeks_minimuma (spisok))
