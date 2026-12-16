def arithmethicOperators() -> None:
    num1: int = 10
    num2: int = 12
    print('Arithmetic Operators')
    print(f'num1 = {num1}, num2 = {num2}')
    print(f'Addition       : {num1} + {num2} = {num1 + num2}')
    print(f'Subtraction    : {num1} - {num2} = {num1 - num2}')
    print(f'Multiplication : {num1} * {num2} = {num1 * num2}')
    print(f'Division       : {num1} / {num2} = {num1 / num2}')
    print(f'Modulo         : {num1} % {num2} = {num1 % num2}')


def assignmentOperators() -> None:
    num: float = 10
    print('\nAssignment Operators:')
    num += 10
    print(f'{num} += 10 -> {num}')
    num -= 13
    print(f'{num} -= 13 -> {num}')
    num *= 3
    print(f'{num} *= 3 -> {num}')
    num /= 7
    print(f'{num} /= 7 -> {num}')
    num %= 2
    print('num + %= 2 ->  + num')
    num = 10
    num &= 12
    print(f'{num} &= 12 -> {num}')
    num |= 12
    print(f'{num} |= 9 -> {num}')
    num ^= 12
    print(f'{num} ^= 25 -> {num}')


def comparisonOperator() -> None:
    num1: int = 10
    num2: int = 12
    print('\nComparison Operators')
    print(f'{num1} == {num2} = {num1 == num2}')
    print(f'{num1} > {num2} = {num1 > num2}')
    print(f'{num1} < {num2} = {num1 < num2}')
    print(f'{num1} >= {num2} = {num1 >= num2}')
    print(f'{num1} <= {num2} = {num1 <= num2}')


def logicalOperator() -> None:
    num1: int = 10
    num2: int = 12
    print('\nLogical Operators')
    print(
        f'({num1} == {num2}) and ({num1} < {num2}) = {(num1 == num2) and (num1 < num2)}'
    )
    print(
        f'({num1} == {num2}) or ({num1} < {num2}) = {(num1 == num2) or (num1 < num2)}'
    )
    print(
        f'not (({num1} == {num2}) or ({num1} < {num2})) = {not ((num1 == num2) or (num1 < num2))}'
    )


def main() -> None:
    arithmethicOperators()
    assignmentOperators()
    comparisonOperator()
    logicalOperator()


if __name__ == '__main__':
    main()
