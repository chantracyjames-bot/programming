from __future__ import annotations


# handles the node logic
class Node:
    def __init__(self, value: int) -> None:
        self.value: int = value                 # takes in the value provided
        self.next: Node | None = None


# handles the linked stack logic
class Stack:
    # creates an empty stack
    def __init__(self) -> None:
        self.head: Node | None = None           # pointer to the top node
        self.size: int = 0                      # number of items in the stack

    # method to check if the linked list is empty
    def is_empty(self) -> bool:
        return self.size == 0                   # returns True if the stack is empty

    # method to push new values to the stack
    def push(self, value: int) -> None:
        new_node = Node(value)            # creates a new node for the new value
        new_node.next = self.head               # links new node to previous top
        self.head = new_node                    # updates head to the new top node
        self.size += 1                          # increases the size by 1

    # method to pop values from the stack
    def pop(self) -> int | None:
        if self.is_empty():                     # checks if the stack is empty
            print("stack is empty")
            return None                         # returns if True
        popped_node = self.head    # popped_node gets the current top node
        assert popped_node is not None
        self.head = popped_node.next            # new top becomes the next node down
        self.size -= 1                          # decreases the size by 1
        return popped_node.value                # returns the removed node's value

    # method to look at the latest value in the stack
    def peek(self) -> int | None:
        if self.is_empty():                     # checks if the stack is empty
            print("stack is empty")
            return None                         # returns if True
        assert self.head is not None
        return self.head.value                  # returns the current value at the top

    # method to return the current size of the stack
    def stack_size(self) -> int:
        return self.size                        # returns the current size

    # method to print the nodes in order
    def traverse(self) -> None:
        current_node = self.head               # starts at the top of the stack
        while current_node:                                 # loops until reaching None
            print(current_node.value, end="- ")             # prints current node's value
            current_node = current_node.next   # moves down to the next node
        print()                                             # adds a new line