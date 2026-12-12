// ==========================================
// Logic
// ==========================================
// - Sort `nums` in ascending order so the smallest and largest values are at
//   the two ends of the array.
// - Since we can replace one element with any integer in [-100000, 100000]
//   (and `nums.length >= 3`, leaving at least one untouched element to replace),
//   we maximize the product of two untouched elements multiplied by either
//   +100000 or -100000.
// - There are only three candidate pairs to check:
//   1. Two largest elements (`nums[n - 1] * nums[n - 2]`) multiplied by `100000`
//      (optimal when both are positive).
//   2. Two smallest elements (`nums[0] * nums[1]`) multiplied by `100000`
//      (optimal when both are negative, since negative * negative = positive).
//   3. Smallest and largest elements (`nums[0] * nums[n - 1]`) multiplied by `-100000`
//      (optimal when one is negative and one is positive, flipping the negative
//      product into a large positive product).
// - Use `long` during multiplication to avoid 32-bit integer overflow (since
//   10^5 * 10^5 * 10^5 = 10^15 exceeds `Integer.MAX_VALUE`).
// - Return the maximum of these three candidates.

// ==========================================
// Algorithm
// ==========================================
// 1. Sort `nums` using `Arrays.sort(nums)` and set `int n = nums.length`.
// 2. Define `long LIMIT = 100000L`.
// 3. Compute `long case1 = (long) nums[n - 1] * nums[n - 2] * LIMIT`.
// 4. Compute `long case2 = (long) nums[0] * nums[1] * LIMIT`.
// 5. Compute `long case3 = (long) nums[0] * nums[n - 1] * (-LIMIT)`.
// 6. Return `(int) Math.max(case1, Math.max(case2, case3))` (or `long` if method signature returns `long`).

// ==========================================
// Java Code
// ==========================================
import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long LIMIT = 100000L; // 10^5

        // Case 1: Two largest elements * 100000
        long case1 = (long) nums[n - 1] * nums[n - 2] * LIMIT;

        // Case 2: Two smallest (negative) elements * 100000
        long case2 = (long) nums[0] * nums[1] * LIMIT;

        // Case 3: Smallest and largest elements * (-100000)
        long case3 = (long) nums[0] * nums[n - 1] * (-LIMIT);

        return Math.max(case1, Math.max(case2, case3));
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: nums = [-5, 7, 0]
//
// Step 1: Sort `nums`
// nums = [-5, 0, 7], n = 3, LIMIT = 100000
//
// Step 2: Evaluate the 3 cases
// - case1 = nums[2] * nums[1] * 100000  = 7 * 0 * 100000      = 0
// - case2 = nums[0] * nums[1] * 100000  = (-5) * 0 * 100000   = 0
// - case3 = nums[0] * nums[2] * -100000 = (-5) * 7 * -100000  = 3500000
//
// Step 3: Take maximum
// Math.max(0, Math.max(0, 3500000)) = 3500000
//
// Output: 3500000

// ==========================================
// Interview Explanation
// ==========================================
// Because we can replace one element with any value in [-10^5, 10^5], we can
// always set that replaced element to either +10^5 or -10^5 to maximize the
// product with two remaining elements. After sorting the array, the maximum
// product of two untouched elements is achieved either by the two largest numbers
// (multiplied by +10^5), the two smallest negative numbers (multiplied by +10^5),
// or the extreme min and max numbers (multiplied by -10^5 if they have opposite
// signs). Checking these three boundary cases in `long` avoids overflow and
// guarantees the optimal answer.

// ==========================================
// Time Complexity
// ==========================================
// O(n log n) where n is the length of `nums`, dominated by `Arrays.sort(nums)`.
// (Can be optimized to O(n) by tracking only the top 2 maximums and bottom 2 minimums).

// ==========================================
// Space Complexity
// ==========================================
// O(log n) auxiliary stack space used by Java's Dual-Pivot Quicksort for primitives.

// ==========================================
// Trick to Remember
// ==========================================
// Sort `nums` -> Compare 3 products:
// 1) `max1 * max2 * 10^5`
// 2) `min1 * min2 * 10^5`
// 3) `min1 * max1 * (-10^5)`