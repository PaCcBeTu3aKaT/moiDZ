def unique_numbers(numbers):
    return set(numbers)


numbers = list(map(int, input("Числа через пробел: ").split()))
print(unique_numbers(numbers))
