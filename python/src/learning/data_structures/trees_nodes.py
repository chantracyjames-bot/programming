from __future__ import annotations


class TreeNode:
    def __init__(self, data: str) -> None:
        self.data: str = data
        self.left: TreeNode | None = None
        self.right: TreeNode | None = None


# Binary tree with a depth of two (root and two children)
class Tree:
    def __init__(self, value: str) -> None:
        self.tree: TreeNode = TreeNode(value)

    def add_left(self, value: str) -> None:
        self.tree.left = TreeNode(value)

    def add_right(self, value: str) -> None:
        self.tree.right = TreeNode(value)


def pre_order_traversal(node: TreeNode | None) -> None:
    if node is None:
        return
    print(node.data, end=', ')
    pre_order_traversal(node.left)
    pre_order_traversal(node.right)


def in_order_traversal(node: TreeNode | None) -> None:
    if node is None:
        return
    in_order_traversal(node.left)
    print(node.data, end=', ')
    in_order_traversal(node.right)


def post_order_traversal(node: TreeNode | None) -> None:
    if node is None:
        return
    post_order_traversal(node.left)
    post_order_traversal(node.right)
    print(node.data, end=', ')


# Implementation without the Tree class
root_node: TreeNode = TreeNode('R')
node_a: TreeNode = TreeNode('A')
node_b: TreeNode = TreeNode('B')

root_node.left = node_a
root_node.right = node_b
