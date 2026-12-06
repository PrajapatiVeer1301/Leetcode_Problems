// ==========================================
// Logic
// ==========================================
// - Create a copy of the `heights` array named `expected` and sort it in
//   non-decreasing order to represent the required student arrangement.
// - Initialize a counter `mismatch = 0` to track indices where students are out of order.
// - Iterate through `heights` and `expected` from index `0` to `heights.length - 1`.
// - If `heights[i] != expected[i]`, increment `mismatch` by 1.
// - Return the final `mismatch` count.

// ==========================================
// Algorithm
// ==========================================
// 1. Clone `heights` into `int[] expected = heights.clone()`.
// 2. Sort `expected` using `Arrays.sort(expected)`.
// 3. Initialize `int mismatch = 0`.
// 4. Loop `int i = 0` to `heights.length - 1`:
//    a. If `heights[i] != expected[i]`, increment `mismatch`.
// 5. Return `mismatch`.

// ==========================================
// Java Code
// ==========================================
import java.util.Arrays;

class Solution {
    public int heightChecker(int[] heights) {
        // Create a copy and sort it to get the expected non-decreasing order
        int[] expected = heights.clone();
        Arrays.sort(expected);

        int mismatch = 0;

        // Compare current order with expected order at every index
        for (int i = 0; i < heights.length; i++) {
            if (heights[i] != expected[i]) {
                mismatch++;
            }
        }

        return mismatch;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: heights = [1, 1, 4, 2, 1, 3]
//
// Step 1: Clone and sort `heights` to get `expected`
// heights  = [1, 1, 4, 2, 1, 3]
// expected = [1, 1, 1, 2, 3, 4]
// mismatch = 0
//
// Step 2: Compare index by index
// - Index 0: 1 == 1 -> Match    (mismatch = 0)
// - Index 1: 1 == 1 -> Match    (mismatch = 0)
// - Index 2: 4 != 1 -> Mismatch (mismatch = 1)
// - Index 3: 2 == 2 -> Match    (mismatch = 1)
// - Index 4: 1 != 3 -> Mismatch (mismatch = 2)
// - Index 5: 3 != 4 -> Mismatch (mismatch = 3)
//
// Output: 3

// ==========================================
// Interview Explanation
// ==========================================
// The problem asks how many elements are not in their sorted positions.
// First, I clone the input array and sort the copy to represent the expected
// ordering of heights. Then, I loop through both arrays simultaneously and
// count every index where the original height differs from the expected
// height. (Note: Since constraints limit heights to 1..100, Counting Sort can
// also optimize this to O(n) time).

// ==========================================
// Time Complexity
// ==========================================
// O(n log n) in the worst case, where n is the length of `heights`,
// dominated by `Arrays.sort(expected)`.

// ==========================================
// Space Complexity
// ==========================================
// O(n) auxiliary space to store the cloned `expected` array.

// ==========================================
// Trick to Remember
// ==========================================
// `expected = heights.clone()` -> `Arrays.sort(expected)` -> Count `heights[i] != expected[i]`.