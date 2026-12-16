import datetime


def main() -> None:
    match datetime.datetime.now().strftime('%A'):
        case 'Monday':
            print('today is monday')
        case 'Tuesday':
            print('today is tuesday')
        case 'Wednesday':
            print('today is wednesday')
        case 'Thursday':
            print('today is thursday')
        case 'Friday':
            print('today is friday')
        case 'Saturday':
            print('today is saturday')
        case 'Sunday':
            print('today is sunday')
        case _:
            print('today is not known')


if __name__ == '__main__':
    main()
