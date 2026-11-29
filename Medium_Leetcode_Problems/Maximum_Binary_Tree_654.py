# ==========================================
# Logic
# ==========================================
# - Find the maximum element from the array.
# - Find the index of the maximum element.
# - Create a TreeNode with the maximum element.
# - Build the left subtree from the elements on the left side of the maximum.
# - Build the right subtree from the elements on the right side of the maximum.
# - Continue this process using recursion.
# - If the array is empty, return None.

# ==========================================
# Algorithm
# ==========================================
# 1. If nums is empty, return None.
# 2. Find the maximum value in the array.
# 3. Find the index of the maximum value.
# 4. Create a TreeNode for the maximum value.
# 5. Build the left subtree from the elements before the index.
# 6. Build the right subtree from the elements after the index.
# 7. Return the root node.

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
    def constructMaximumBinaryTree(self, nums: list[int]) -> TreeNode | None:
        # Base case: If array is empty, return None.
        if not nums:
            return None

        # Find the maximum value and its index.
        max_val = max(nums)
        max_index = nums.index(max_val)

        # Create the root node.
        root = TreeNode(max_val)

        # Build the left subtree.
        root.left = self.constructMaximumBinaryTree(
            nums[:max_index]
        )

        # Build the right subtree.
        root.right = self.constructMaximumBinaryTree(
            nums[max_index + 1:]
        )

        return root

# ==========================================
# Dry Run
# ==========================================
# Input: nums = [3, 2, 1, 6, 0, 5]
#
# Step 1:
# Maximum = 6
# Root = 6
# Left = [3, 2, 1]
# Right = [0, 5]
#
# Step 2:
# Left array [3, 2, 1]
# Maximum = 3
# Root = 3
# Left = []
# Right = [2, 1]
#
# Step 3:
# Array [2, 1]
# Maximum = 2
# Root = 2
# Left = []
# Right = [1]
#
# Step 4:
# Array [1]
# Root = 1
#
# Step 5:
# Right array [0, 5]
# Maximum = 5
# Root = 5
# Left = [0]
# Right = []
#
# Step 6:
# Array [0]
# Root = 0
#
# Final Tree:
#     6
#    / \
#   3   5
#    \  /
#    2 0
#     \
#      1
#
# Output: [6, 3, 5, null, 2, 0, null, null, 1]

# ==========================================
# Interview Explanation
# ==========================================
# I use recursion to construct the Maximum Binary Tree.
# First, I find the maximum element in the current array.
# I create a TreeNode using that maximum value.
# Then I recursively build the left subtree using elements
# before the maximum index and the right subtree using
# elements after the maximum index.
# Finally, I return the root node.

# ==========================================
# Time Complexity
# ==========================================
# O(n^2) in the worst case.
# Finding the maximum takes O(n) for each recursive call.
# If the array is already sorted, recursion can become
# highly unbalanced.

# ==========================================
# Space Complexity
# ==========================================
# O(n^2) in the worst case due to array slicing.
# Recursive call stack can also take O(n) space.

# ==========================================
# Trick to Remember
# ==========================================
# Maximum = Root.
# Left side of maximum = Left Subtree.
# Right side of maximum = Right Subtree.
# Repeat the same process using recursion.