from __future__ import annotations


# handles the node logic
class Node:
    def __init__(self, value: int) -> None:
        self.value: int = value                 # takes in the value provided
        self.next: Node | None = None           # pointer to the next node


# handles the linked queue logic
class Queue:
    # creates an empty queue
    def __init__(self) -> None:
        self.front: Node | None = None          # represents the first in line
        self.rear: Node | None = None           # represents the last in line
        self.size: int = 0                      # represents the size of the queue

    # method to check if the linked queue is empty
    def is_empty(self) -> bool:
        return self.size == 0                   # returns True if the queue is empty

    # method to enqueue items to the queue
    def enqueue(self, value: int) -> None:
        new_node = Node(value)            # creates a new node for the new value
        if self.rear is None:                   # if the queue is currently empty
            self.front = self.rear = new_node   # sets front and rear to new_node
        else:
            self.rear.next = new_node           # links new_node after current rear
            self.rear = new_node                # advances rear to new_node
        self.size += 1                          # increases the size by 1

    # method to dequeue items from the queue
    def dequeue(self) -> int | None:
        if self.is_empty():                     # checks if the queue is empty
            print("queue is empty")
            return None                         # returns if True
        dequeued = self.front      # gets the front node
        assert dequeued is not None
        self.front = dequeued.next              # advances front to the next node
        self.size -= 1                          # decreases the size by 1
        if self.front is None:                  # if queue is now empty
            self.rear = None                    # resets rear to None
        return dequeued.value                   # returns the dequeued value

    # method to look at the front value in the queue
    def peek(self) -> int | None:
        if self.is_empty():                     # checks if the queue is empty
            print("queue is empty")
            return None                         # returns if True
        assert self.front is not None
        return self.front.value                 # returns the value at the front

    # method to return the current size of the queue
    def get_size(self) -> int:
        return self.size                        # returns the current size

    # method to print the nodes in order
    def traverse(self) -> None:
        current_node = self.front               # starts at the front of the queue
        while current_node:                                  # loops until reaching None
            print(current_node.value, end="- ")              # prints current node's value
            current_node = current_node.next    # moves to the next node
        print()                                              # adds a new line