// ==========================================
// Logic
// ==========================================
// - First check if `s` and `t` have the same length; if `s.length() != t.length()`,
//   they cannot be anagrams, so return `false`.
// - Since inputs consist of lowercase English letters ('a'-'z'), use a fixed-size
//   integer frequency array `count` of length 26 (`new int[26]`).
// - Loop through each index `i` from `0` to `s.length() - 1`:
//   - Increment the count for character `s.charAt(i)` (`count[s.charAt(i) - 'a']++`).
//   - Decrement the count for character `t.charAt(i)` (`count[t.charAt(i) - 'a']--`).
// - Iterate over the 26 buckets in `count`: if any value is non-zero, return `false`.
// - If all buckets are zero, return `true`.
// - (Follow-up for Unicode: Replace `int[26]` with a `HashMap<Integer, Integer>`
//   iterating over Unicode code points via `s.codePoints()` and `t.codePoints()`).

// ==========================================
// Algorithm
// ==========================================
// 1. If `s.length() != t.length()`, return `false`.
// 2. Initialize `int[] count = new int[26]`.
// 3. Loop `int i = 0` to `s.length() - 1`:
//    a. Increment `count[s.charAt(i) - 'a']++`.
//    b. Decrement `count[t.charAt(i) - 'a']--`.
// 4. Loop through each `int c` in `count`:
//    a. If `c != 0`, return `false`.
// 5. Return `true`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public boolean isAnagram(String s, String t) {
        // Lengths must match for t to be an anagram of s
        if (s.length() != t.length()) {
            return false;
        }

        // Fixed-size frequency table for 26 lowercase English letters
        int[] count = new int[26];

        // Increment for characters in s, decrement for characters in t
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        // Verify all character counts balance out to zero
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }

        return true;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Example 1: s = "anagram", t = "nagaram"
// s.length() (7) == t.length() (7) -> proceed
//
// Loop through i = 0..6:
// - i = 0: 'a' (+1), 'n' (-1) -> count['a']=1, count['n']=-1
// - i = 1: 'n' (+1), 'a' (-1) -> count['a']=0, count['n']=0
// - i = 2: 'a' (+1), 'g' (-1) -> count['a']=1, count['g']=-1
// - i = 3: 'g' (+1), 'a' (-1) -> count['a']=0, count['g']=0
// - i = 4: 'r' (+1), 'r' (-1) -> count['r']=0
// - i = 5: 'a' (+1), 'a' (-1) -> count['a']=0
// - i = 6: 'm' (+1), 'm' (-1) -> count['m']=0
//
// Check `count` array: all 26 entries are 0 -> return true!
//
// Example 2: s = "rat", t = "car"
// - After loop: count['t'] = +1, count['c'] = -1, all others 0
// - Check `count` array: count['c'] != 0 -> return false!

// ==========================================
// Interview Explanation
// ==========================================
// Two strings are anagrams if and only if they have identical character
// frequencies. Rather than sorting both strings in O(n log n) time, I verify
// equal lengths first and use a 26-element integer array to track net character
// counts in a single pass—incrementing for `s` and decrementing for `t`. If every
// bucket returns to zero, both strings contain the exact same multiset of
// characters. For the Unicode follow-up, I would swap `int[26]` for a
// `HashMap<Integer, Integer>` keyed by Unicode code points (`s.codePoints()`),
// which safely handles supplementary characters beyond 16-bit `char`.

// ==========================================
// Time Complexity
// ==========================================
// O(n) where n is the length of string `s` (and `t`).
// We iterate once over the n characters and once over the constant 26 buckets.

// ==========================================
// Space Complexity
// ==========================================
// O(1) auxiliary space, since the integer array always has a fixed size of 26
// regardless of input string length (or O(k) for k distinct Unicode code points).

// ==========================================
// Trick to Remember
// ==========================================
// `s.length() == t.length()` -> `int[] count = new int[26]` ->
// `count[s.charAt(i) - 'a']++` and `count[t.charAt(i) - 'a']--` -> all zeros!