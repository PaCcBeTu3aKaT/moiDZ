def liniya (dlina, napravlenie, simvol):
    if napravlenie == "г":
        print (simvol * dlina)
    elif napravlenie == "в":
        for i in range (dlina):
            print (simvol)


dlina = int (input ("Введите длину линии: "))
napravlenie = input ("Направление (г — горизонтальное, в — вертикальное): ")
simvol = input ("Введите символ: ")
liniya (dlina, napravlenie, simvol)
