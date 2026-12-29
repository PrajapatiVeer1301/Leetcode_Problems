# ==========================================
# Logic
# ==========================================
# - Take advantage of the Binary Search Tree (BST) property:
#   - All nodes in the left subtree have values smaller than `curr.val`.
#   - All nodes in the right subtree have values larger than `curr.val`.
# - Starting from `root`:
#   - If both `p` and `q` are smaller than `curr`, the LCA must be in the left subtree.
#   - If both `p` and `q` are larger than `curr`, the LCA must be in the right subtree.
#   - Otherwise, `curr` is the split point (one is on the left, one is on the right,
#     or `curr` itself equals `p` or `q`), so `curr` is the Lowest Common Ancestor.

# ==========================================
# Algorithm
# ==========================================
# 1. Initialize `curr = root`.
# 2. While `curr` is not None:
#    a. If `p.val < curr.val and q.val < curr.val`, move left: `curr = curr.left`.
#    b. Else if `p.val > curr.val and q.val > curr.val`, move right: `curr = curr.right`.
#    c. Else, return `curr`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def lowestCommonAncestor(self, root: 'TreeNode', p: 'TreeNode', q: 'TreeNode') -> 'TreeNode':
        curr = root

        while curr:
            # Both p and q are in the left subtree
            if p.val < curr.val and q.val < curr.val:
                curr = curr.left
            # Both p and q are in the right subtree
            elif p.val > curr.val and q.val > curr.val:
                curr = curr.right
            # Split point found (or curr itself is p or q) -> curr is the LCA
            else:
                return curr

# ==========================================
# Dry Run
# ==========================================
# Example 1: root = [6, 2, 8, 0, 4, 7, 9, null, null, 3, 5], p = 2, q = 8
# - curr = 6: 2 < 6 and 8 > 6 (split point) -> returns Node(6)
#
# Example 2: root = [6, 2, 8, 0, 4, 7, 9, null, null, 3, 5], p = 2, q = 4
# - curr = 6: 2 < 6 and 4 < 6 -> move left to Node(2)
# - curr = 2: 2 == 2 (not strictly both smaller or both larger) -> returns Node(2)

# ==========================================
# Interview Explanation
# ==========================================
# Unlike a general binary tree where we might need to explore both subtrees,
# the ordering property of a BST lets us directly decide which subtree
# contains both `p` and `q`. Using an iterative approach with a single
# pointer `curr`, we move left if both nodes are smaller, right if both are
# larger, and return `curr` the moment they split or match `curr`. This
# avoids recursion overhead and achieves O(1) extra space.

# ==========================================
# Time Complexity
# ==========================================
# O(h) where h is the height of the BST (O(log n) for a balanced BST, O(n) worst case for a skewed BST).

# ==========================================
# Space Complexity
# ==========================================
# O(1) — Only a single `curr` pointer is used.

# ==========================================
# Trick to Remember
# ==========================================
# Both smaller -> go left | Both larger -> go right | Split or match -> return `curr`!