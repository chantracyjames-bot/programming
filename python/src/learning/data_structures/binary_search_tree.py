from __future__ import annotations


class TreeNode:
    def __init__(self, data: int) -> None:
        self.data: int = data
        self.left: TreeNode | None = None
        self.right: TreeNode | None = None

    def in_order_traversal(self, node: TreeNode | None) -> None:
        if node is None:
            return
        self.in_order_traversal(node.left)
        print(node.data, end=', ')
        self.in_order_traversal(node.right)


def binary_search(node: TreeNode | None, target: int) -> TreeNode | None:
    if node is None:
        return None
    if node.data == target:
        return node
    if target < node.data:
        return binary_search(node.left, target)
    return binary_search(node.right, target)


def get_lowest_node(node: TreeNode | None) -> TreeNode | None:
    if node is None:
        return None
    current: TreeNode = node
    while current.left is not None:
        current = current.left
    return current


def get_highest_node(node: TreeNode | None) -> TreeNode | None:
    if node is None:
        return None
    current: TreeNode = node
    while current.right is not None:
        current = current.right
    return current


def insert_node(node: TreeNode | None, value: int) -> TreeNode:
    if node is None:
        return TreeNode(value)
    if value > node.data:
        node.right = insert_node(node.right, value)
    elif value < node.data:
        node.left = insert_node(node.left, value)
    return node


def delete_node(node: TreeNode | None, value: int) -> TreeNode | None:
    if node is None:
        return None

    if value < node.data:
        node.left = delete_node(node.left, value)
    elif value > node.data:
        node.right = delete_node(node.right, value)
    else:
        if node.left is None:
            return node.right
        if node.right is None:
            return node.left

        successor = get_lowest_node(node.right)
        assert successor is not None
        node.data = successor.data
        node.right = delete_node(node.right, successor.data)

    return node


# Example
root = TreeNode(10)
node_a = TreeNode(7)
node_b = TreeNode(13)
node_c = TreeNode(6)
node_d = TreeNode(8)
node_e = TreeNode(12)
node_f = TreeNode(14)

root.left = node_a
root.right = node_b

node_a.left = node_c
node_a.right = node_d
node_b.left = node_e
node_b.right = node_f
