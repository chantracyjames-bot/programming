class MyClass:
    public_var: int = 1
    __private_var: int = 2
    _protected_var: int = 3

    def public_func() -> None:
        pass

    def __private_func() -> None:
        pass

    def _protected_func() -> None:
        pass

    def __init__(self) -> None:
        print("class constructor")
