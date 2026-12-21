# ==========================================
# Logic
# ==========================================
# - Use Depth-First Search (DFS / Recursion) to traverse from root to every leaf,
#   building the path number as we go down.
# - At each node, update the running number: `current_sum = current_sum * 10 + node.val`.
# - Base Case 1: If `node is None`, return `0`.
# - Base Case 2 (Leaf Node): If `not node.left and not node.right`, return
#   `current_sum` because this completes one root-to-leaf number.
# - Recursive Step: Return the sum of the numbers formed in the left and right
#   subtrees: `dfs(node.left, current_sum) + dfs(node.right, current_sum)`.

# ==========================================
# Algorithm
# ==========================================
# 1. Define helper function `dfs(node, current_sum)`.
# 2. If `not node`, return `0`.
# 3. Update `current_sum = current_sum * 10 + node.val`.
# 4. If `not node.left and not node.right`, return `current_sum`.
# 5. Return `dfs(node.left, current_sum) + dfs(node.right, current_sum)`.
# 6. Call and return `dfs(root, 0)`.

# ==========================================
# Python Code
# ==========================================
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution:
    def sumNumbers(self, root: TreeNode | None) -> int:
        def dfs(node: TreeNode | None, current_sum: int) -> int:
            if not node:
                return 0

            # Append the current node's digit to the path number
            current_sum = current_sum * 10 + node.val

            # If this is a leaf node, return the completed number
            if not node.left and not node.right:
                return current_sum

            # Sum up the numbers from left and right subtrees
            return dfs(node.left, current_sum) + dfs(node.right, current_sum)

        return dfs(root, 0)

# ==========================================
# Dry Run
# ==========================================
# Example 2: root = [4, 9, 0, 5, 1]
#
# - dfs(node(4), 0) -> current_sum = 0 * 10 + 4 = 4
#   - Left: dfs(node(9), 4) -> current_sum = 4 * 10 + 9 = 49
#     - Left: dfs(node(5), 49) -> current_sum = 49 * 10 + 5 = 495 (leaf -> returns 495)
#     - Right: dfs(node(1), 49) -> current_sum = 49 * 10 + 1 = 491 (leaf -> returns 491)
#     - Returns 495 + 491 = 986
#   - Right: dfs(node(0), 4) -> current_sum = 4 * 10 + 0 = 40 (leaf -> returns 40)
# - Returns 986 + 40 = 1026
#
# Output: 1026

# ==========================================
# Interview Explanation
# ==========================================
# Each root-to-leaf path forms a base-10 integer, so as I traverse downward
# using DFS, I shift the accumulated value left by one decimal place and add
# the current node's digit (`current_sum * 10 + node.val`). Whenever I hit a
# leaf node (both children are None), I return that completed number. Summing
# the left and right recursive calls aggregates every path's number cleanly
# in a single pass.

# ==========================================
# Time Complexity
# ==========================================
# O(n) where n is the number of nodes in the binary tree, since each node is
# visited once.

# ==========================================
# Space Complexity
# ==========================================
# O(h) auxiliary space for the recursion call stack, where h is the height of
# the tree (O(log n) for a balanced tree, O(n) in the worst case for a skewed tree).

# ==========================================
# Trick to Remember
# ==========================================
# `current_sum = current_sum * 10 + node.val` ->
# Leaf? Return `current_sum` -> Else: `dfs(left) + dfs(right)`!