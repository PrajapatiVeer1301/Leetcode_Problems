// ==========================================
// Logic
// ==========================================
// - Initialize `lines` to 1 (since at least one line is required) and `currentWidth` to 0.
// - Iterate through each character in the string `s`.
// - Find the pixel width `w` of the current character using `widths[c - 'a']`.
// - Check if adding `w` to `currentWidth` exceeds 100 pixels.
// - If it exceeds 100, increment `lines` by 1 and reset `currentWidth` to `w`.
// - Otherwise, add `w` to `currentWidth`.
// - Return an array containing `[lines, currentWidth]`.

// ==========================================
// Algorithm
// ==========================================
// 1. Initialize lines = 1 and currentWidth = 0.
// 2. Loop through each character c in s.toCharArray():
//    a. Calculate w = widths[c - 'a'].
//    b. If currentWidth + w > 100:
//       - Increment lines by 1.
//       - Set currentWidth = w.
//    c. Else:
//       - Add w to currentWidth.
// 3. Return new int[]{lines, currentWidth}.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public int[] numberOfLines(int[] widths, String s) {
        int lines = 1;        // Total number of lines (starts at 1)
        int currentWidth = 0; // Pixel width used on the current line

        for (char c : s.toCharArray()) {
            // Get the pixel width of the current character ('a' -> 0, 'b' -> 1, ...)
            int w = widths[c - 'a'];

            if (currentWidth + w > 100) {
                // Exceeds 100 pixels; wrap character onto a new line
                lines++;
                currentWidth = w;
            } else {
                // Fits on the current line; add its width
                currentWidth += w;
            }
        }

        return new int[]{lines, currentWidth};
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: widths = [4, 10, 10, 10, ...], s = "bbbcccdddaaa"
// ('a' has width 4; 'b', 'c', 'd' have width 10)
// lines = 1, currentWidth = 0
//
// Step 1: Process "bbbcccddd" (9 characters, each width 10)
// currentWidth = 9 * 10 = 90
// lines = 1
//
// Step 2: Process 1st 'a' (width = 4)
// currentWidth + 4 = 90 + 4 = 94 <= 100
// currentWidth = 94, lines = 1
//
// Step 3: Process 2nd 'a' (width = 4)
// currentWidth + 4 = 94 + 4 = 98 <= 100
// currentWidth = 98, lines = 1
//
// Step 4: Process 3rd 'a' (width = 4)
// currentWidth + 4 = 98 + 4 = 102 > 100 (Exceeds limit!)
// Start a new line: lines = 2, currentWidth = 4
//
// Output: [2, 4]

// ==========================================
// Interview Explanation
// ==========================================
// I simulate writing the string character by character while keeping track
// of the total line count and the current line's pixel width. For each
// character, I look up its width using ASCII offset (`c - 'a'`). If adding
// the character keeps the current line within 100 pixels, I add its width;
// otherwise, I increment the line counter and start the new line with that
// character's width.

// ==========================================
// Time Complexity
// ==========================================
// O(n) where n is the length of string s.
// Each character in the string is processed once in O(1) time.

// ==========================================
// Space Complexity
// ==========================================
// O(1) auxiliary space (or O(n) due to toCharArray(), which can be avoided
// by using s.charAt(i) in a standard for-loop).

// ==========================================
// Trick to Remember
// ==========================================
// Start `lines = 1`, `width = 0`.
// Map char to index: `widths[c - 'a']`.
// If `width + w > 100` -> `lines++` and reset `width = w`.