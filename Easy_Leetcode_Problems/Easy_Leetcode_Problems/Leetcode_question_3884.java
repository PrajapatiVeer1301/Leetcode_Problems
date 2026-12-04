// ==========================================
// Logic
// ==========================================
// - Find the length `n` of the string `s`.
// - Iterate `i` from `0` up to `(n + 1) / 2` (since comparing `i` and `n - i - 1`
//   is symmetric around the middle of the string).
// - For each index `i`, check if `s.charAt(i)` equals `s.charAt(n - i - 1)`.
// - Because we scan from left to right starting at 0, the first match found
//   is guaranteed to be the smallest index; return `i` immediately.
// - If no match is found after checking up to the middle, return -1.

// ==========================================
// Algorithm
// ==========================================
// 1. Set `int n = s.length()`.
// 2. Loop `int i = 0` while `i < (n + 1) / 2`:
//    a. If `s.charAt(i) == s.charAt(n - i - 1)`, return `i`.
// 3. Return `-1`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        // Only need to check up to the middle element (inclusive for odd lengths)
        for (int i = 0; i < (n + 1) / 2; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                // First match from the left is guaranteed to be the smallest index
                return i;
            }
        }

        return -1;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: s = "abcacbd"
// n = 7
// Loop condition: i < (7 + 1) / 2 -> i < 4 (checks i = 0, 1, 2, 3)
//
// Step 1: i = 0
// Compare s.charAt(0) ('a') and s.charAt(7 - 0 - 1) = s.charAt(6) ('d')
// 'a' == 'd' -> false
//
// Step 2: i = 1
// Compare s.charAt(1) ('b') and s.charAt(7 - 1 - 1) = s.charAt(5) ('b')
// 'b' == 'b' -> true!
// Immediately return 1.
//
// Output: 1

// ==========================================
// Interview Explanation
// ==========================================
// Since we need the smallest index `i` where `s.charAt(i)` matches its mirror
// position `s.charAt(n - i - 1)`, we iterate from index 0 up to the midpoint
// of the string. Checking past the midpoint is unnecessary because the pairs
// are symmetric. Returning on the first match guarantees the smallest index,
// and returning -1 at the end handles cases where no characters match.

// ==========================================
// Time Complexity
// ==========================================
// O(n) in the worst case, where n is the length of string `s`.
// Specifically, it performs at most ceil(n / 2) character comparisons.

// ==========================================
// Space Complexity
// ==========================================
// O(1) auxiliary space, using only integer variables.

// ==========================================
// Trick to Remember
// ==========================================
// Scan from `0` to midpoint -> Check `s.charAt(i) == s.charAt(n - i - 1)` -> Return first hit!
