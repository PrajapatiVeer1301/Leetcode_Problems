// ==========================================
// Logic
// ==========================================
// - Convert the immutable input string `s` into a mutable `char[]` array `res`
//   so characters at odd indices can be updated in-place.
// - Iterate through only the odd indices (`i = 1, 3, 5, ...`) up to `res.length - 1`.
// - At each odd index `i`:
//   - Convert the digit character `res[i]` to its integer value using `res[i] - '0'`.
//   - Add this integer offset to the ASCII value of the preceding character `res[i - 1]`.
//   - Cast the resulting sum back to `char` and store it at `res[i]`.
// - Convert the modified `char[]` array back into a `String` and return it.

// ==========================================
// Algorithm
// ==========================================
// 1. Convert `s` to a character array: `char[] res = s.toCharArray()`.
// 2. Loop `int i = 1` to `res.length - 1` with step `i += 2`:
//    a. Set `res[i] = (char) (res[i - 1] + (res[i] - '0'))`.
// 3. Return `new String(res)`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public String replaceDigits(String s) {
        // Convert string to char array for O(1) in-place character updates
        char[] res = s.toCharArray();

        // Iterate over odd indices (1, 3, 5, ...)
        for (int i = 1; i < res.length; i += 2) {
            // Shift the previous character by the integer value of the current digit
            res[i] = (char) (res[i - 1] + (res[i] - '0'));
        }

        return new String(res);
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: s = "a1c1e1"
// res = ['a', '1', 'c', '1', 'e', '1']
//
// Step 1: i = 1
// - res[0] = 'a' (ASCII 97), res[1] = '1' -> '1' - '0' = 1
// - res[1] = (char) (97 + 1) = (char) 98 = 'b'
// - res = ['a', 'b', 'c', '1', 'e', '1']
//
// Step 2: i = 3
// - res[2] = 'c' (ASCII 99), res[3] = '1' -> '1' - '0' = 1
// - res[3] = (char) (99 + 1) = (char) 100 = 'd'
// - res = ['a', 'b', 'c', 'd', 'e', '1']
//
// Step 3: i = 5
// - res[4] = 'e' (ASCII 101), res[5] = '1' -> '1' - '0' = 1
// - res[5] = (char) (101 + 1) = (char) 102 = 'f'
// - res = ['a', 'b', 'c', 'd', 'e', 'f']
//
// Output: "abcdef"

// ==========================================
// Interview Explanation
// ==========================================
// Since Java strings are immutable, modifying characters directly in a String
// would create unnecessary intermediate objects. Instead, I convert `s` into a
// `char[]` array and iterate strictly over odd indices (`i += 2`). At each odd
// index, I subtract `'0'` from the digit character to get its numeric offset,
// add it to the preceding character's ASCII code, and cast back to `char`.
// Finally, I construct and return the resulting `String` in a single pass.

// ==========================================
// Time Complexity
// ==========================================
// O(n) where n is the length of string `s`.
// Converting to `char[]`, looping through odd indices, and building the
// final `String` all run in linear time.

// ==========================================
// Space Complexity
// ==========================================
// O(n) auxiliary space to store the `char[]` array of length n.

// ==========================================
// Trick to Remember
// ==========================================
// `s.toCharArray()` -> Loop `i = 1; i < n; i += 2` ->
// `res[i] = (char) (res[i - 1] + (res[i] - '0'))`!