// ==========================================
// Logic
// ==========================================
// - Use a StringBuilder as a stack to keep track of valid non-removed characters.
// - Iterate through each character `c` in the string `s`.
// - If the stack is not empty, calculate the absolute ASCII difference `diff`
//   between the top character of the stack and the current character `c`.
// - If `diff == 1` (standard adjacent letters like 'a' and 'b') or `diff == 25`
//   (circular adjacent letters 'a' and 'z'), they form a consecutive pair.
// - Remove the top character from the stack (`deleteCharAt`) and skip adding `c`.
// - Otherwise, append `c` to the stack.
// - Convert the StringBuilder to a String and return it.

// ==========================================
// Algorithm
// ==========================================
// 1. Initialize a `StringBuilder stack = new StringBuilder()`.
// 2. Loop through each character `c` in `s.toCharArray()`:
//    a. If `stack.length() > 0`:
//       - Calculate `int diff = Math.abs(stack.charAt(stack.length() - 1) - c)`.
//       - If `diff == 1 || diff == 25`:
//         - Remove the last character from `stack` and `continue`.
//    b. Append `c` to `stack`.
// 3. Return `stack.toString()`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {
            int len = stack.length();
            if (len > 0) {
                // Find the absolute ASCII difference with the top character on stack
                int diff = Math.abs(stack.charAt(len - 1) - c);

                // diff == 1 (e.g., 'a' & 'b') or diff == 25 ('a' & 'z' circular)
                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(len - 1);
                    continue;
                }
            }

            stack.append(c);
        }

        return stack.toString();
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: s = "adcb"
// stack = ""
//
// Step 1: c = 'a'
// stack is empty -> append 'a' -> stack = "a"
//
// Step 2: c = 'd'
// Top of stack = 'a'. diff = |'a' - 'd'| = 3 (not 1 or 25)
// Append 'd' -> stack = "ad"
//
// Step 3: c = 'c'
// Top of stack = 'd'. diff = |'d' - 'c'| = 1 (Match!)
// Pop 'd' from stack -> stack = "a"
//
// Step 4: c = 'b'
// Top of stack = 'a'. diff = |'a' - 'b'| = 1 (Match!)
// Pop 'a' from stack -> stack = ""
//
// Output: ""

// ==========================================
// Interview Explanation
// ==========================================
// Removing adjacent pairs and shifting remaining elements causes newly adjacent
// characters to potentially form new pairs, which is a classic stack pattern.
// I use a StringBuilder as a stack and iterate left-to-right through the string.
// For each character, I check its ASCII difference with the character at the top
// of the stack. If the difference is 1 or 25 (accounting for the circular 'a'-'z'
// wrap-around), I pop the stack; otherwise, I push the current character.

// ==========================================
// Time Complexity
// ==========================================
// O(n) in the worst case, where n is the length of string `s`.
// Each character is pushed onto and popped from the stack at most once.

// ==========================================
// Space Complexity
// ==========================================
// O(n) auxiliary space in the worst case (when no characters are removed)
// to store characters in the StringBuilder.

// ==========================================
// Trick to Remember
// ==========================================
// Adjacent removals = Stack!
// Consecutive check (including circular 'a'-'z'): `Math.abs(top - c) == 1 || == 25`.