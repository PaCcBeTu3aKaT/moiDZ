chislo = int (input ("Введите целое число: "))
rezultat = ""

for cifra in str (abs (chislo)):
    if cifra != "3" and cifra != "6":
        rezultat += cifra

if rezultat == "":
    rezultat = "0"

rezultat = int (rezultat)

if chislo < 0:
    rezultat = -rezultat

print (rezultat)
