# ==========================================
# Logic
# ==========================================
# - A Binary Search Tree (BST) maintains the property that all nodes in the
#   left subtree are smaller than the current node, and all nodes in the right
#   subtree are larger.
# - Use Recursion to traverse down the tree until finding a `None` position:
#   - Base Case: If `root is None`, create and return `TreeNode(val)`.
#   - If `val < root.val`, recursively insert into the left subtree:
#     `root.left = self.insertIntoBST(root.left, val)`.
#   - If `val > root.val`, recursively insert into the right subtree:
#     `root.right = self.insertIntoBST(root.right, val)`.
# - Return `root` to preserve parent-child links back up the call stack.

# ==========================================
# Algorithm
# ==========================================
# 1. If `not root`, return `TreeNode(val)`.
# 2. If `val < root.val`:
#    a. Set `root.left = self.insertIntoBST(root.left, val)`.
# 3. Else (`val > root.val`):
#    a. Set `root.right = self.insertIntoBST(root.right, val)`.
# 4. Return `root`.

# ==========================================
# Python Code
# ==========================================
from typing import Optional

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution:
    def insertIntoBST(self, root: Optional[TreeNode], val: int) -> Optional[TreeNode]:
        # Base case: found an empty spot, create and return the new node
        if not root:
            return TreeNode(val)

        # Traverse left or right following the BST property
        if val < root.val:
            root.left = self.insertIntoBST(root.left, val)
        else:
            root.right = self.insertIntoBST(root.right, val)

        return root

# ==========================================
# Dry Run
# ==========================================
# Input: root = [4, 2, 7, 1, 3], val = 5
#
# Call 1: insertIntoBST(node(4), 5)
# - 5 > 4 -> go right: node(4).right = insertIntoBST(node(7), 5)
#
# Call 2: insertIntoBST(node(7), 5)
# - 5 < 7 -> go left: node(7).left = insertIntoBST(None, 5)
#
# Call 3: insertIntoBST(None, 5)
# - Base case hit! Return TreeNode(5)
#
# Unwinding:
# - node(7).left becomes node(5), returns node(7)
# - node(4).right remains node(7), returns node(4)
#
# Output: [4, 2, 7, 1, 3, 5]

# ==========================================
# Interview Explanation
# ==========================================
# Since the problem allows any valid BST structure after insertion and
# guarantees `val` is unique, the cleanest approach is to insert `val` as a
# new leaf node. Using recursion, we compare `val` with the current node's
# value to decide whether to go left or right. Once we reach a `None` link,
# we instantiate and return the new `TreeNode`, and the recursive return
# values automatically re-attach it to its parent. This runs in O(h) time,
# and if we want O(1) space, we can convert the recursion into a `while` loop.

# ==========================================
# Time Complexity
# ==========================================
# O(h) where h is the height of the BST.
# - Balanced BST: O(log n)
# - Skewed BST (worst case): O(n)

# ==========================================
# Space Complexity
# ==========================================
# O(h) auxiliary space due to the recursion call stack.
# - Balanced BST: O(log n)
# - Skewed BST (worst case): O(n)
# (Can be optimized to O(1) using an iterative `while` loop.)

# ==========================================
# Trick to Remember
# ==========================================
# `if not root: return TreeNode(val)` ->
# Go left if smaller, right if larger -> re-assign child pointer -> `return root`