// ==========================================
// Logic
// ==========================================
// - Use Depth-First Search (DFS / Recursion) to traverse from root to every leaf,
//   building the path number as we go down.
// - At each node, update the running number: `currentSum = currentSum * 10 + node.val`.
// - Base Case 1: If `node == null`, return `0`.
// - Base Case 2 (Leaf Node): If `node.left == null && node.right == null`, return
//   `currentSum` because this completes one root-to-leaf number.
// - Recursive Step: Return the sum of the numbers formed in the left and right
//   subtrees: `dfs(node.left, currentSum) + dfs(node.right, currentSum)`.

// ==========================================
// Algorithm
// ==========================================
// 1. Call helper method `dfs(root, 0)` from `sumNumbers`.
// 2. Inside `dfs(TreeNode node, int currentSum)`:
//    a. If `node == null`, return `0`.
//    b. Update `currentSum = currentSum * 10 + node.val`.
//    c. If `node.left == null && node.right == null`, return `currentSum`.
//    d. Return `dfs(node.left, currentSum) + dfs(node.right, currentSum)`.

// ==========================================
// Java Code
// ==========================================
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }

    private int dfs(TreeNode node, int currentSum) {
        if (node == null) {
            return 0;
        }

        // Append the current node's digit to the path number
        currentSum = currentSum * 10 + node.val;

        // If this is a leaf node, return the completed number
        if (node.left == null && node.right == null) {
            return currentSum;
        }

        // Sum up the numbers from left and right subtrees
        return dfs(node.left, currentSum) + dfs(node.right, currentSum);
    }
}

// ==========================================
// Dry Run
// ==========================================
// Example 2: root = [4, 9, 0, 5, 1]
//
// - dfs(node(4), 0) -> currentSum = 0 * 10 + 4 = 4
//   - Left: dfs(node(9), 4) -> currentSum = 4 * 10 + 9 = 49
//     - Left: dfs(node(5), 49) -> currentSum = 49 * 10 + 5 = 495 (leaf -> returns 495)
//     - Right: dfs(node(1), 49) -> currentSum = 49 * 10 + 1 = 491 (leaf -> returns 491)
//     - Returns 495 + 491 = 986
//   - Right: dfs(node(0), 4) -> currentSum = 4 * 10 + 0 = 40 (leaf -> returns 40)
// - Returns 986 + 40 = 1026
//
// Output: 1026

// ==========================================
// Interview Explanation
// ==========================================
// Each root-to-leaf path forms a base-10 integer, so as I traverse downward
// using DFS, I shift the accumulated value left by one decimal place and add
// the current node's digit (`currentSum * 10 + node.val`). Whenever I hit a
// leaf node (both children are null), I return that completed number. Summing
// the left and right recursive calls aggregates every path's number cleanly
// in a single pass.

// ==========================================
// Time Complexity
// ==========================================
// O(n) where n is the number of nodes in the binary tree, since each node is
// visited once.

// ==========================================
// Space Complexity
// ==========================================
// O(h) auxiliary space for the recursion call stack, where h is the height of
// the tree (O(log n) for a balanced tree, O(n) in the worst case for a skewed tree).

// ==========================================
// Trick to Remember
// ==========================================
// `currentSum = currentSum * 10 + node.val` ->
// Leaf? Return `currentSum` -> Else: `dfs(left) + dfs(right)`!