// ==========================================
// Logic
// ==========================================
// - An ugly number is a positive integer whose only prime factors are 2, 3, and 5.
// - If `n <= 0`, return `false` immediately (0 and negative numbers are never ugly).
// - Repeatedly divide `n` by 2, 3, and 5 as long as it is evenly divisible by them.
// - If the final value of `n` becomes `1`, it had no other prime factors -> return `true`.
// - Otherwise, return `false`.

// ==========================================
// Algorithm
// ==========================================
// 1. If `n <= 0`, return `false`.
// 2. While `n % 2 == 0`, set `n = n / 2`.
// 3. While `n % 3 == 0`, set `n = n / 3`.
// 4. While `n % 5 == 0`, set `n = n / 5`.
// 5. Return `n == 1`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public boolean isUgly(int n) {
        // 0 and negative numbers are not ugly numbers
        if (n <= 0) {
            return false;
        }

        // Keep dividing n by 2, 3, and 5 while divisible
        while (n % 2 == 0) {
            n /= 2;
        }
        while (n % 3 == 0) {
            n /= 3;
        }
        while (n % 5 == 0) {
            n /= 5;
        }

        // If only 1 remains, all prime factors were 2, 3, or 5
        return n == 1;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Example 1: n = 6
// - 6 > 0 -> proceed
// - 6 % 2 == 0 -> n = 3
// - 3 % 3 == 0 -> n = 1
// - 1 % 5 != 0
// - n == 1 -> returns true
//
// Example 3: n = 14
// - 14 > 0 -> proceed
// - 14 % 2 == 0 -> n = 7
// - 7 % 3 != 0, 7 % 5 != 0
// - n == 1 (7 == 1) -> returns false

// ==========================================
// Interview Explanation
// ==========================================
// To check if a number contains only 2, 3, and 5 as its prime factors,
// I first rule out non-positive numbers (`n <= 0`). Then I divide `n`
// repeatedly by 2, 3, and 5 until it is no longer divisible by any of them.
// If the remaining value is 1, the number is ugly; otherwise, another prime
// factor is left over, so I return false.

// ==========================================
// Time Complexity
// ==========================================
// O(log n) — We divide `n` by 2, 3, or 5 in each step.

// ==========================================
// Space Complexity
// ==========================================
// O(1) — No extra memory is used.

// ==========================================
// Trick to Remember
// ==========================================
// `if (n <= 0) return false;` -> divide out 2, 3, and 5 -> `return n == 1;`