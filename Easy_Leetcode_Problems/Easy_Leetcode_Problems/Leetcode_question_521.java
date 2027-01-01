// ==========================================
// Logic
// ==========================================
// - A string is always a subsequence of itself.
// - Case 1: If `a` equals `b`, every subsequence of `a` is also a subsequence of `b`
//   (and vice versa). Therefore, no uncommon subsequence exists -> return -1.
// - Case 2: If `a` does not equal `b`, the longer string cannot be a subsequence
//   of the shorter string (and if they have the same length, they still cannot be
//   subsequences of each other since they differ). So return `Math.max(a.length(), b.length())`.

// ==========================================
// Algorithm
// ==========================================
// 1. Check if `a.equals(b)`. If true, return `-1`.
// 2. Otherwise, return `Math.max(a.length(), b.length())`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public int findLUSlength(String a, String b) {
        if (a.equals(b)) {
            return -1;
        }
        return Math.max(a.length(), b.length());
    }
}

// ==========================================
// Dry Run
// ==========================================
// Example 1: a = "aba", b = "cdc"
// - a.equals(b)? False
// - Math.max(3, 3) -> returns 3
//
// Example 2: a = "aaa", b = "aaa"
// - a.equals(b)? True -> returns -1

// ==========================================
// Interview Explanation
// ==========================================
// This problem boils down to two simple cases. If the two strings are identical,
// every subsequence of one is also a subsequence of the other, so the answer is -1.
// If they are different, the longer string (or either string if they are the same
// length) is guaranteed to be an uncommon subsequence because it cannot fit inside
// the other string. Thus, returning the maximum length solves it directly.

// ==========================================
// Time Complexity
// ==========================================
// O(min(m, n)) — Where `m` and `n` are the lengths of `a` and `b` (for `a.equals(b)`).

// ==========================================
// Space Complexity
// ==========================================
// O(1) — No extra memory is used.

// ==========================================
// Trick to Remember
// ==========================================
// Equal strings -> -1 | Different strings -> max(len(a), len(b))!