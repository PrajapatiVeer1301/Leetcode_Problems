// ==========================================
// Logic
// ==========================================
// - We want numbers from 1 to `n` in lexicographical (dictionary) order
//   using O(n) time and O(1) extra space.
// - Treat the numbers as an implicit prefix tree (DFS traversal starting at `curr = 1`).
// - For each of the `n` iterations:
//   1. Add `curr` to the result list.
//   2. Try to go deeper by multiplying by 10 (`curr * 10 <= n`).
//   3. Otherwise, move to the next sibling (`curr++`). If the last digit is 9
//      or `curr + 1 > n`, backtrack by dividing by 10 until we can safely increment.

// ==========================================
// Algorithm
// ==========================================
// 1. Create `List<Integer> result = new ArrayList<>()` and initialize `int curr = 1`.
// 2. Loop `n` times:
//    a. `result.add(curr)`.
//    b. If `curr * 10 <= n`, set `curr *= 10`.
//    c. Else:
//       i. While `curr % 10 == 9 || curr + 1 > n`, set `curr /= 10`.
//       ii. Increment `curr++`.
// 3. Return `result`.

// ==========================================
// Java Code
// ==========================================
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> lexicalOrder(int n) {
        List<Integer> result = new ArrayList<>();
        int curr = 1;

        for (int i = 0; i < n; i++) {
            result.add(curr);

            // Go deeper if multiplying by 10 stays within range [1, n]
            if (curr * 10 <= n) {
                curr *= 10;
            } else {
                // Backtrack if last digit is 9 or incrementing exceeds n
                while (curr % 10 == 9 || curr + 1 > n) {
                    curr /= 10;
                }
                curr++;
            }
        }

        return result;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Example 1: n = 13
// - i=0: add 1  -> 1*10 <= 13 -> curr = 10
// - i=1: add 10 -> 10*10 > 13 -> curr = 11
// - i=2: add 11 -> curr = 12
// - i=3: add 12 -> curr = 13
// - i=4: add 13 -> 13+1 > 13 -> curr = 13/10 = 1 -> curr = 2
// - i=5..12: adds 2, 3, 4, 5, 6, 7, 8, 9
//
// Output: [1, 10, 11, 12, 13, 2, 3, 4, 5, 6, 7, 8, 9]

// ==========================================
// Interview Explanation
// ==========================================
// Sorting numbers as strings would take O(n log n) time and extra space.
// Instead, I simulate a pre-order DFS traversal iteratively using a single
// variable `curr` starting at 1. At each step, I add `curr` to the result.
// I prefer going deeper (`curr * 10`) if it doesn't exceed `n`. Otherwise, I
// backtrack (`curr /= 10`) whenever the current branch ends (either hitting
// digit `9` or exceeding `n`) and then increment `curr` to visit the next
// lexicographical number.

// ==========================================
// Time Complexity
// ==========================================
// O(n) — Each number from 1 to `n` is visited once, and each division
// backtracks through digits in amortized O(1) time per step.

// ==========================================
// Space Complexity
// ==========================================
// O(1) auxiliary space (excluding the required output list `result`).

// ==========================================
// Trick to Remember
// ==========================================
// Go down (`*10 <= n`) -> else backtrack while (`%10 == 9` or `+1 > n`) -> `curr++`!