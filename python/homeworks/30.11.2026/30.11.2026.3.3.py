kolichestvo = 0

for chislo in range (100, 10000):
    stroka = str (chislo)
    raznye = True

    for cifra in stroka:
        if stroka.count (cifra) > 1:
            raznye = False
            break

    if raznye:
        kolichestvo += 1

print (kolichestvo)
