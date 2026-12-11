// ==========================================
// Logic
// ==========================================
// - First check if `s` and `goal` have the exact same length; if not, `s` can
//   never be rotated to form `goal`, so return `false`.
// - Concatenate `s` with itself (`s + s`). This doubled string contains every
//   possible left-shift rotation of `s` as a contiguous substring.
// - Check if `goal` exists as a substring inside `s + s` using `.contains(goal)`.
// - Return the boolean result.

// ==========================================
// Algorithm
// ==========================================
// 1. If `s.length() != goal.length()`, return `false`.
// 2. Concatenate `String doubled = s + s`.
// 3. Return `doubled.contains(goal)`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public boolean rotateString(String s, String goal) {
        // Lengths must match, and any valid rotation of s will be a substring of s + s
        return s.length() == goal.length() && (s + s).contains(goal);
    }
}

// ==========================================
// Dry Run
// ==========================================
// Example 1: s = "abcde", goal = "cdeab"
// - Step 1: Check lengths -> s.length() (5) == goal.length() (5) -> true
// - Step 2: Concatenate s + s -> "abcdeabcde"
// - Step 3: Check if "cdeab" is inside "abcdeabcde":
//           "ab[cdeab]cde" -> Found!
// - Output: true
//
// Example 2: s = "abcde", goal = "abced"
// - Step 1: Check lengths -> 5 == 5 -> true
// - Step 2: Concatenate s + s -> "abcdeabcde"
// - Step 3: Check if "abced" is inside "abcdeabcde" -> Not found!
// - Output: false

// ==========================================
// Interview Explanation
// ==========================================
// Instead of simulating up to n shifts one by one, we can observe that
// concatenating `s` with itself (`s + s`) produces a string containing all
// possible cyclic rotations of `s` as substrings of length `n`. After verifying
// that `s` and `goal` have equal lengths (to prevent partial substring matches
// when `goal` is shorter), we simply check whether `goal` is a substring of `s + s`.

// ==========================================
// Time Complexity
// ==========================================
// O(n) where n is the length of string `s` (or O(n^2) depending on the
// internal substring search implementation, though KMP/Rabin-Karp achieves O(n)).

// ==========================================
// Space Complexity
// ==========================================
// O(n) auxiliary space to store the concatenated string `s + s` of length 2n.

// ==========================================
// Trick to Remember
// ==========================================
// Same length + `goal` inside `s + s` -> `s.length() == goal.length() && (s + s).contains(goal)`.