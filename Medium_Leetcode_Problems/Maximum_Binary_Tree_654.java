// ==========================================
// Logic
// ==========================================
// - Find the maximum element from the array.
// - Find the index of the maximum element.
// - Create a TreeNode with the maximum element.
// - Build the left subtree from the elements on the left side of the maximum.
// - Build the right subtree from the elements on the right side of the maximum.
// - Continue this process using recursion.
// - If the array is empty, return null.

// ==========================================
// Algorithm
// ==========================================
// 1. If nums is empty, return null.
// 2. Find the maximum value in the array.
// 3. Find the index of the maximum value.
// 4. Create a TreeNode for the maximum value.
// 5. Build the left subtree from the elements before the index.
// 6. Build the right subtree from the elements after the index.
// 7. Return the root node.

// ==========================================
// Java Code
// ==========================================
import java.util.Arrays;

// Definition for a binary tree node.
// public class TreeNode {
//     int val;
//     TreeNode left;
//     TreeNode right;
//     TreeNode() {}
//     TreeNode(int val) { this.val = val; }
//     TreeNode(int val, TreeNode left, TreeNode right) {
//         this.val = val;
//         this.left = left;
//         this.right = right;
//     }
// }

class Solution {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        // Base case: If array is empty, return null.
        if (nums == null || nums.length == 0) {
            return null;
        }

        // Find the maximum value and its index.
        int maxVal = nums[0];
        int maxIndex = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > maxVal) {
                maxVal = nums[i];
                maxIndex = i;
            }
        }

        // Create the root node.
        TreeNode root = new TreeNode(maxVal);

        // Build the left subtree.
        root.left = constructMaximumBinaryTree(
            Arrays.copyOfRange(nums, 0, maxIndex)
        );

        // Build the right subtree.
        root.right = constructMaximumBinaryTree(
            Arrays.copyOfRange(nums, maxIndex + 1, nums.length)
        );

        return root;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: nums = [3, 2, 1, 6, 0, 5]
//
// Step 1:
// Maximum = 6
// Root = 6
// Left = [3, 2, 1]
// Right = [0, 5]
//
// Step 2:
// Left array [3, 2, 1]
// Maximum = 3
// Root = 3
// Left = []
// Right = [2, 1]
//
// Step 3:
// Array [2, 1]
// Maximum = 2
// Root = 2
// Left = []
// Right = [1]
//
// Step 4:
// Array [1]
// Root = 1
//
// Step 5:
// Right array [0, 5]
// Maximum = 5
// Root = 5
// Left = [0]
// Right = []
//
// Step 6:
// Array [0]
// Root = 0
//
// Final Tree:
//     6
//    / \
//   3   5
//    \  /
//    2 0
//     \
//      1
//
// Output: [6, 3, 5, null, 2, 0, null, null, 1]

// ==========================================
// Interview Explanation
// ==========================================
// I use recursion to construct the Maximum Binary Tree.
// First, I find the maximum element in the current array.
// I create a TreeNode using that maximum value.
// Then I recursively build the left subtree using elements
// before the maximum index and the right subtree using
// elements after the maximum index.
// Finally, I return the root node.

// ==========================================
// Time Complexity
// ==========================================
// O(n^2) in the worst case.
// Finding the maximum takes O(n) for each recursive call.
// If the array is already sorted, recursion can become
// highly unbalanced.

// ==========================================
// Space Complexity
// ==========================================
// O(n^2) in the worst case due to array copying/slicing.
// Recursive call stack can also take O(n) space.

// ==========================================
// Trick to Remember
// ==========================================
// Maximum = Root.
// Left side of maximum = Left Subtree.
// Right side of maximum = Right Subtree.
// Repeat the same process using recursion.