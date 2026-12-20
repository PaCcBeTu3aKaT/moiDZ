def union(first, second):
    return first | second


if __name__ == "__main__":
    first = set(input("Первое множество через пробел: ").split())
    second = set(input("Второе множество через пробел: ").split())
    print(union(first, second))
