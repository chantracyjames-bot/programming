import os


def main() -> None:
    # writes into a file
    with open('file.name', 'w') as file:
        file.writelines('hi')

    # adds onto a file
    with open('file.name', 'a') as file:
        file.writelines('hello')

    # read from a file
    with open('file.name', 'r') as file:
        print(file.read())

    # removes a file
    os.remove('file.name')


if __name__ == '__main__':
    main()
