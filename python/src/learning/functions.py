def func_none() -> None:
    # accepts nothing, returns nothing
    return


def func_nome() -> int:
    # accepts nothing, returns something
    return 1


def func_some(var: int) -> None:
    # accepts something, returns nothing
    return


def func_var(var: int) -> int:
    # returns a variable
    return var


def func_args(*args) -> None:
    # arbitrary arguments
    for i in args:
        print(i, end=', ')


def func_kwargs(**kwargs) -> None:
    # arbitrary keyword arguments
    for i in kwargs:
        print(f'{i}: {kwargs.get(i)}', end=', ')


def main() -> None:
    print(func_none())
    print(func_nome())
    print(func_some(1))
    print(func_var(1))

    func_args(1, 2, 3, 4, 5)
    func_kwargs(hello='hi', hi='hello')


if __name__ == '__main__':
    main()
