// ==========================================
// Logic
// ==========================================
// - Initialize an empty `StringBuilder` named `sb` to efficiently concatenate
//   words from the beginning of the `words` array without creating many
//   intermediate `String` objects.
// - Iterate through each `word` in `words` in order:
//   - Append `word` to `sb`.
//   - If `sb.length() == s.length()`, compare `sb.toString().equals(s)` and
//     return the result directly (since appending any more words would exceed
//     `s.length()`).
//   - If `sb.length() > s.length()`, return `false` immediately because `s`
//     cannot be formed by concatenating more words.
// - If the loop finishes and `sb.length()` is still less than `s.length()`,
//   return `false`.

// ==========================================
// Algorithm
// ==========================================
// 1. Initialize `StringBuilder sb = new StringBuilder()`.
// 2. For each `String word` in `words`:
//    a. Call `sb.append(word)`.
//    b. If `sb.length() == s.length()`:
//       - Return `sb.toString().equals(s)`.
//    c. If `sb.length() > s.length()`:
//       - Return `false`.
// 3. Return `false`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (String word : words) {
            sb.append(word);

            // If lengths match, check exact equality right away
            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }

            // If length exceeds s, s cannot be a prefix string of words
            if (sb.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Example 1: s = "iloveleetcode", words = ["i", "love", "leetcode", "apples"]
// s.length() = 13
//
// - word = "i"        -> sb = "i"             (length 1 < 13)
// - word = "love"     -> sb = "ilove"         (length 5 < 13)
// - word = "leetcode" -> sb = "iloveleetcode" (length 13 == 13)
//   sb.toString().equals("iloveleetcode") -> true!
//
// Output: true
//
// Example 2: s = "iloveleetcode", words = ["apples", "i", "love", "leetcode"]
// - word = "apples"   -> sb = "apples"        (length 6 < 13)
// - word = "i"        -> sb = "applesi"       (length 7 < 13)
// - word = "love"     -> sb = "applesilove"   (length 11 < 13)
// - word = "leetcode" -> sb = "applesiloveleetcode" (length 19 > 13) -> return false!

// ==========================================
// Interview Explanation
// ==========================================
// A valid prefix string must match the exact concatenation of the first `k`
// elements of `words`. Using a `StringBuilder` avoids the O(n^2) overhead of
// repeated Java string concatenation. As we append each word, we check the
// length: as soon as `sb.length()` equals `s.length()`, we verify equality once
// and return; if it exceeds `s.length()`, we terminate early and return `false`.

// ==========================================
// Time Complexity
// ==========================================
// O(n) where n is the length of `s` (plus the length of the single word that
// causes `sb.length()` to reach or exceed `n`, capped by constraints).
// Early stopping ensures we do not process unnecessary trailing words.

// ==========================================
// Space Complexity
// ==========================================
// O(n) auxiliary space for the `StringBuilder` buffer (storing up to `s.length()`
// characters plus at most one overflowing word).

// ==========================================
// Trick to Remember
// ==========================================
// `StringBuilder sb` -> append each `word` ->
// `if (sb.length() == s.length()) return sb.toString().equals(s);`
// `if (sb.length() > s.length()) return false;`