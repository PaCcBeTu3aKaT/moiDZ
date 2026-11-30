kolichestvo = 0

for chislo in range (100, 1000):
    stroka = str (chislo)

    for cifra in stroka:
        if stroka.count (cifra) == 2:
            kolichestvo += 1
            break

print (kolichestvo)
