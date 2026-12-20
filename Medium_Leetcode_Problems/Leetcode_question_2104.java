// ==========================================
// Logic
// ==========================================
// - We need to find the sum of `(max - min)` for every contiguous subarray.
// - Use `long` for the total sum to prevent 32-bit integer overflow (since
//   `nums[i]` can be up to 10^9 and there are up to n*(n+1)/2 subarrays).
// - Outer loop (`i`): picks the starting index of the subarray.
//   - Initialize `minVal = nums[i]` and `maxVal = nums[i]`.
// - Inner loop (`j`): expands the subarray to the right (`j = i` to `n - 1`).
//   - Update `minVal = Math.min(minVal, nums[j])`.
//   - Update `maxVal = Math.max(maxVal, nums[j])`.
//   - Add `(maxVal - minVal)` to `totalSum`.
// - Return `totalSum`.

// ==========================================
// Algorithm
// ==========================================
// 1. Initialize `long totalSum = 0` and `int n = nums.length`.
// 2. Loop `int i = 0` to `n - 1`:
//    a. Set `int minVal = nums[i]` and `int maxVal = nums[i]`.
//    b. Loop `int j = i` to `n - 1`:
//       - `minVal = Math.min(minVal, nums[j]);`
//       - `maxVal = Math.max(maxVal, nums[j]);`
//       - `totalSum += (maxVal - minVal);`
// 3. Return `totalSum`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public long subArrayRanges(int[] nums) {
        long totalSum = 0;
        int n = nums.length;

        // Outer loop picks the starting index of the subarray
        for (int i = 0; i < n; i++) {
            int minVal = nums[i];
            int maxVal = nums[i];

            // Inner loop expands the subarray to the right
            for (int j = i; j < n; j++) {
                minVal = Math.min(minVal, nums[j]);
                maxVal = Math.max(maxVal, nums[j]);

                // Add current subarray's range to total sum
                totalSum += (maxVal - minVal);
            }
        }

        return totalSum;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: nums = [1, 2, 3]
// totalSum = 0
//
// i = 0:
// - j = 0 -> [1]:       min=1, max=1 -> range=0 -> totalSum=0
// - j = 1 -> [1, 2]:    min=1, max=2 -> range=1 -> totalSum=1
// - j = 2 -> [1, 2, 3]: min=1, max=3 -> range=2 -> totalSum=3
//
// i = 1:
// - j = 1 -> [2]:       min=2, max=2 -> range=0 -> totalSum=3
// - j = 2 -> [2, 3]:    min=2, max=3 -> range=1 -> totalSum=4
//
// i = 2:
// - j = 2 -> [3]:       min=3, max=3 -> range=0 -> totalSum=4
//
// Output: 4

// ==========================================
// Interview Explanation
// ==========================================
// Given `nums.length <= 1000`, an O(n^2) nested loop solution is simple,
// readable, and passes comfortably within time limits. By keeping running
// `minVal` and `maxVal` variables as the inner loop expands the subarray,
// we compute each subarray's range in O(1) time instead of rescanning it.
// Using `long` for `totalSum` avoids integer overflow for large values.

// ==========================================
// Time Complexity
// ==========================================
// O(n^2) where n is the length of `nums` (two nested loops).

// ==========================================
// Space Complexity
// ==========================================
// O(1) auxiliary space — only a few scalar variables are used.

// ==========================================
// Trick to Remember
// ==========================================
// Use `long totalSum = 0` -> Two loops (`i`, `j = i`) ->
// Track running `minVal` & `maxVal` -> `totalSum += (maxVal - minVal)`!