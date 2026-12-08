// ==========================================
// Logic
// ==========================================
// - Check if the length `n` of `nums` is less than 3; if so, return 0 because an
//   arithmetic subarray requires at least three elements.
// - Initialize `totalSlices = 0` to store the overall count and `current = 0` to
//   track the number of new arithmetic subarrays ending at the current index `i`.
// - Iterate `i` from `2` to `n - 1`:
//   - Check if the consecutive differences match: `nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]`.
//   - If they match, the arithmetic sequence extends by one element, creating `current + 1`
//     new arithmetic subarrays ending at `i`. Increment `current` by 1 and add it to `totalSlices`.
//   - If they do not match, the streak is broken; reset `current = 0`.
// - Return `totalSlices`.

// ==========================================
// Algorithm
// ==========================================
// 1. Set `int n = nums.length`. If `n < 3`, return `0`.
// 2. Initialize `int totalSlices = 0` and `int current = 0`.
// 3. Loop `int i = 2` to `n - 1`:
//    a. If `nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]`:
//       - Increment `current` by 1.
//       - Add `current` to `totalSlices`.
//    b. Else:
//       - Reset `current = 0`.
// 4. Return `totalSlices`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int n = nums.length;
        if (n < 3) {
            return 0;
        }

        int totalSlices = 0;
        int current = 0; // Number of arithmetic subarrays ending at index i

        for (int i = 2; i < n; i++) {
            // Check if the last three elements share the same common difference
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                current++;
                totalSlices += current;
            } else {
                // Sequence broken; reset streak counter
                current = 0;
            }
        }

        return totalSlices;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: nums = [1, 2, 3, 4]
// n = 4
// totalSlices = 0, current = 0
//
// Step 1: i = 2 (elements: 1, 2, 3)
// nums[2] - nums[1] = 3 - 2 = 1
// nums[1] - nums[0] = 2 - 1 = 1
// Differences match -> current = 0 + 1 = 1 (new slice: [1, 2, 3])
// totalSlices = 0 + 1 = 1
//
// Step 2: i = 3 (elements: 2, 3, 4)
// nums[3] - nums[2] = 4 - 3 = 1
// nums[2] - nums[1] = 3 - 2 = 1
// Differences match -> current = 1 + 1 = 2 (new slices: [2, 3, 4] and [1, 2, 3, 4])
// totalSlices = 1 + 2 = 3
//
// Output: 3

// ==========================================
// Interview Explanation
// ==========================================
// Instead of checking all O(n^2) subarrays individually, I use a single-pass
// dynamic programming approach with O(1) space. Whenever three consecutive
// elements share the same difference, any arithmetic subarray ending at the
// previous index can be extended to the current index, plus we form one new
// subarray of length 3. Therefore, I maintain a running streak `current` that
// increments by 1 on each valid extension and adds to `totalSlices`, resetting
// to 0 whenever the common difference changes.

// ==========================================
// Time Complexity
// ==========================================
// O(n) where n is the length of `nums`.
// The array is traversed once from index 2 to n - 1.

// ==========================================
// Space Complexity
// ==========================================
// O(1) auxiliary space, as only two integer counters (`totalSlices` and
// `current`) are used.

// ==========================================
// Trick to Remember
// ==========================================
// Same difference (`nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]`) ->
// `current++` and `totalSlices += current`; otherwise reset `current = 0`.