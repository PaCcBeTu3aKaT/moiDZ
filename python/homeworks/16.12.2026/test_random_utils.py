import random_utils

nachalo = int (input ("Начало диапазона: "))
konec = int (input ("Конец диапазона: "))
kolichestvo = int (input ("Количество элементов: "))

print ("Случайное число:", random_utils.sluchaynoe_chislo (nachalo, konec))
spisok = random_utils.sluchayniy_spisok (kolichestvo, nachalo, konec)
print ("Список:", spisok)
print ("Перемешанный список:", random_utils.peremeshat (spisok))
