def main() -> None:
    col_list: list[int]       = [1, 2, 3, 4, 5]
    col_tupl: tuple[int, ...] = (1, 2, 3, 4, 5)
    col_dict: dict[int, int]  = {1: 1, 2: 2, 3: 3, 4: 4, 5: 5}
    col_set : set[int]        = {1, 2, 3, 4, 5}
    
    print(col_list)
    print(col_tupl)
    print(col_dict)
    print(col_set)
    
if __name__ == '__main__':
    main()