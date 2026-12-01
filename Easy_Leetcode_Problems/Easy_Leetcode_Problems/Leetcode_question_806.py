# ==========================================
# Logic
# ==========================================
# - Initialize `lines` to 1 (since at least one line is required) and `current_width` to 0.
# - Iterate through each character in the string `s`.
# - Find the pixel width `w` of the current character using `widths[ord(char) - ord('a')]`.
# - Check if adding `w` to `current_width` exceeds 100 pixels.
# - If it exceeds 100, increment `lines` by 1 and reset `current_width` to `w`.
# - Otherwise, add `w` to `current_width`.
# - Return a list containing `[lines, current_width]`.

# ==========================================
# Algorithm
# ==========================================
# 1. Initialize lines = 1 and current_width = 0.
# 2. Loop through each character char in s:
#    a. Calculate w = widths[ord(char) - ord('a')].
#    b. If current_width + w > 100:
#       - Increment lines by 1.
#       - Set current_width = w.
#    c. Else:
#       - Add w to current_width.
# 3. Return [lines, current_width].

# ==========================================
# Python Code
# ==========================================
class Solution:
    def numberOfLines(self, widths: list[int], s: str) -> list[int]:
        lines = 1          # Total number of lines (starts at 1)
        current_width = 0  # Pixel width used on the current line

        for char in s:
            # Get the pixel width of the current character ('a' -> 0, 'b' -> 1, ...)
            w = widths[ord(char) - ord('a')]

            if current_width + w > 100:
                # Exceeds 100 pixels; wrap character onto a new line
                lines += 1
                current_width = w
            else:
                # Fits on the current line; add its width
                current_width += w

        return [lines, current_width]

# ==========================================
# Dry Run
# ==========================================
# Input: widths = [4, 10, 10, 10, ...], s = "bbbcccdddaaa"
# ('a' has width 4; 'b', 'c', 'd' have width 10)
# lines = 1, current_width = 0
#
# Step 1: Process "bbbcccddd" (9 characters, each width 10)
# current_width = 9 * 10 = 90
# lines = 1
#
# Step 2: Process 1st 'a' (width = 4)
# current_width + 4 = 90 + 4 = 94 <= 100
# current_width = 94, lines = 1
#
# Step 3: Process 2nd 'a' (width = 4)
# current_width + 4 = 94 + 4 = 98 <= 100
# current_width = 98, lines = 1
#
# Step 4: Process 3rd 'a' (width = 4)
# current_width + 4 = 98 + 4 = 102 > 100 (Exceeds limit!)
# Start a new line: lines = 2, current_width = 4
#
# Output: [2, 4]

# ==========================================
# Interview Explanation
# ==========================================
# I simulate writing the string character by character while keeping track
# of the total line count and the current line's pixel width. For each
# character, I look up its width using ASCII offset (`ord(char) - ord('a')`).
# If adding the character keeps the current line within 100 pixels, I add its
# width; otherwise, I increment the line counter and start the new line with
# that character's width.

# ==========================================
# Time Complexity
# ==========================================
# O(n) where n is the length of string s.
# Each character in the string is processed once in O(1) time.

# ==========================================
# Space Complexity
# ==========================================
# O(1) auxiliary space.
# Only two integer variables (`lines` and `current_width`) are used regardless
# of input size.

# ==========================================
# Trick to Remember
# ==========================================
# Start `lines = 1`, `width = 0`.
# Map char to index: `widths[ord(char) - ord('a')]`.
# If `width + w > 100` -> `lines += 1` and reset `width = w`.












