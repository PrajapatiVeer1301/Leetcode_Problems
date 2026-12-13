# ==========================================
# Logic
# ==========================================
# - Convert the immutable input string `s` into a mutable list of characters `res`
#   so elements at odd indices can be updated directly.
# - Iterate through only the odd indices (`i = 1, 3, 5, ...`) up to `len(res) - 1`.
# - At each odd index `i`:
#   - Convert the digit character `res[i]` to an integer using `int(res[i])`.
#   - Get the ASCII value of the preceding character `res[i - 1]` using `ord(res[i - 1])`.
#   - Add the integer offset to the ASCII value and convert back to a character
#     using `chr(...)`, storing it at `res[i]`.
# - Join the modified list back into a single string with `"".join(res)` and return it.

# ==========================================
# Algorithm
# ==========================================
# 1. Convert `s` to a list of characters: `res = list(s)`.
# 2. Loop `i` from `1` to `len(res) - 1` with step `2`:
#    a. Set `res[i] = chr(ord(res[i - 1]) + int(res[i]))`.
# 3. Return `"".join(res)`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def replaceDigits(self, s: str) -> str:
        # Convert string to a list for O(1) character updates
        res = list(s)

        # Iterate over odd indices (1, 3, 5, ...)
        for i in range(1, len(res), 2):
            # Shift the previous character by the integer value of the current digit
            res[i] = chr(ord(res[i - 1]) + int(res[i]))

        return "".join(res)

# ==========================================
# Dry Run
# ==========================================
# Input: s = "a1c1e1"
# res = ['a', '1', 'c', '1', 'e', '1']
#
# Step 1: i = 1
# - res[0] = 'a' (ASCII 97), res[1] = '1' -> int('1') = 1
# - res[1] = chr(97 + 1) = chr(98) = 'b'
# - res = ['a', 'b', 'c', '1', 'e', '1']
#
# Step 2: i = 3
# - res[2] = 'c' (ASCII 99), res[3] = '1' -> int('1') = 1
# - res[3] = chr(99 + 1) = chr(100) = 'd'
# - res = ['a', 'b', 'c', 'd', 'e', '1']
#
# Step 3: i = 5
# - res[4] = 'e' (ASCII 101), res[5] = '1' -> int('1') = 1
# - res[5] = chr(101 + 1) = chr(102) = 'f'
# - res = ['a', 'b', 'c', 'd', 'e', 'f']
#
# Output: "abcdef"

# ==========================================
# Interview Explanation
# ==========================================
# Because Python strings are immutable, modifying characters directly in a string
# would repeatedly allocate new string objects. Instead, I convert `s` into a
# list of characters and iterate strictly over odd indices (`range(1, len(res), 2)`).
# At each odd index, I use `ord()` to get the ASCII value of the preceding letter,
# add the integer value of the current digit, and convert the result back to a
# character with `chr()`. Finally, I join the list into a string in linear time.

# ==========================================
# Time Complexity
# ==========================================
# O(n) where n is the length of string `s`.
# Converting to a list, iterating through odd indices, and joining the final
# string all run in linear time.

# ==========================================
# Space Complexity
# ==========================================
# O(n) auxiliary space to store the `res` character list of length n.

# ==========================================
# Trick to Remember
# ==========================================
# `res = list(s)` -> Loop `range(1, len(res), 2)` ->
# `res[i] = chr(ord(res[i - 1]) + int(res[i]))` -> `"".join(res)`!