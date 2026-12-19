import random


def sluchaynoe_chislo (nachalo, konec):
    return random.randint (nachalo, konec)


def sluchayniy_spisok (kolichestvo, nachalo=1, konec=100):
    spisok = []
    for i in range (kolichestvo):
        spisok.append (sluchaynoe_chislo (nachalo, konec))
    return spisok


def peremeshat (spisok):
    random.shuffle (spisok)
    return spisok
