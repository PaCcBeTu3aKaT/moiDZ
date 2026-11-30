def kolichestvo_cifr (chislo):
    return len (str (abs (chislo)))


chislo = int (input ("Введите число: "))
print (kolichestvo_cifr (chislo))
