from __future__ import annotations


class TreeNode:
    def __init__(self, data: int) -> None:
        self.data: int = data
        self.left: TreeNode | None = None
        self.right: TreeNode | None = None
        self.height: int = 1

    def get_height(self, node: TreeNode | None) -> int:
        if not node:
            return 0
        return node.height

    def get_balance(self, node: TreeNode | None) -> int:
        if not node:
            return 0
        return self.get_height(node.left) - self.get_height(node.right)

    def _update_height(self, node: TreeNode) -> None:
        node.height = 1 + max(
            self.get_height(node.left),
            self.get_height(node.right),
        )

    def right_rotate(self, y: TreeNode) -> TreeNode:
        x: TreeNode = y.left  # type: ignore[assignment]
        t2: TreeNode | None = x.right

        x.right = y
        y.left = t2

        self._update_height(y)
        self._update_height(x)
        return x

    def left_rotate(self, x: TreeNode) -> TreeNode:
        y: TreeNode = x.right  # type: ignore[assignment]
        t2: TreeNode | None = y.left

        y.left = x
        x.right = t2

        self._update_height(x)
        self._update_height(y)
        return y

    def _rebalance(self, node: TreeNode) -> TreeNode:
        self._update_height(node)
        balance: int = self.get_balance(node)

        # Left-Left
        if balance > 1 and self.get_balance(node.left) >= 0:
            return self.right_rotate(node)

        # Left-Right
        if balance > 1 and self.get_balance(node.left) < 0:
            node.left = self.left_rotate(node.left)  # type: ignore[arg-type]
            return self.right_rotate(node)

        # Right-Right
        if balance < -1 and self.get_balance(node.right) <= 0:
            return self.left_rotate(node)

        # Right-Left
        if balance < -1 and self.get_balance(node.right) > 0:
            node.right = self.right_rotate(node.right)  # type: ignore[arg-type]
            return self.left_rotate(node)

        return node

    def insert_node(self, node: TreeNode | None, value: int) -> TreeNode:
        if not node:
            return TreeNode(value)

        if value < node.data:
            node.left = self.insert_node(node.left, value)
        elif value > node.data:
            node.right = self.insert_node(node.right, value)
        else:
            return node

        return self._rebalance(node)

    def get_lowest_node(self, node: TreeNode) -> TreeNode:
        current: TreeNode = node
        while current.left is not None:
            current = current.left
        return current

    def delete_node(self, node: TreeNode | None, value: int) -> TreeNode | None:
        if not node:
            return None

        if value < node.data:
            node.left = self.delete_node(node.left, value)
        elif value > node.data:
            node.right = self.delete_node(node.right, value)
        else:
            if node.left is None:
                return node.right
            if node.right is None:
                return node.left

            successor: TreeNode = self.get_lowest_node(node.right)
            node.data = successor.data
            node.right = self.delete_node(node.right, successor.data)

        return self._rebalance(node)
