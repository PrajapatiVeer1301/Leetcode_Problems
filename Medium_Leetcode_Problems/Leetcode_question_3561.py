# ==========================================
# Logic
# ==========================================
# - Use a list as a stack to keep track of valid non-removed characters.
# - Iterate through each character `char` in the string `s`.
# - If the stack is not empty, calculate the absolute ASCII difference `diff`
#   between the top character of the stack (`stack[-1]`) and `char`.
# - If `diff == 1` (standard adjacent letters like 'a' and 'b') or `diff == 25`
#   (circular adjacent letters 'a' and 'z'), they form a consecutive pair.
# - Remove the top character from the stack (`stack.pop()`) and skip adding `char`.
# - Otherwise, append `char` to the stack.
# - Join all characters in the stack into a single string and return it.

# ==========================================
# Algorithm
# ==========================================
# 1. Initialize an empty list `stack = []`.
# 2. Loop through each character `char` in `s`:
#    a. If `stack` is not empty:
#       - Calculate `diff = abs(ord(stack[-1]) - ord(char))`.
#       - If `diff == 1 or diff == 25`:
#         - Pop the last element from `stack` and `continue`.
#    b. Append `char` to `stack`.
# 3. Return `"".join(stack)`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def resultingString(self, s: str) -> str:
        stack = []

        for char in s:
            if stack:
                # Find the absolute ASCII difference with the top character on stack
                diff = abs(ord(stack[-1]) - ord(char))

                # diff == 1 (e.g., 'a' & 'b') or diff == 25 ('a' & 'z' circular)
                if diff == 1 or diff == 25:
                    stack.pop()
                    continue

            stack.append(char)

        return "".join(stack)

# ==========================================
# Dry Run
# ==========================================
# Input: s = "adcb"
# stack = []
#
# Step 1: char = 'a'
# stack is empty -> append 'a' -> stack = ['a']
#
# Step 2: char = 'd'
# Top of stack = 'a'. diff = |ord('a') - ord('d')| = 3 (not 1 or 25)
# Append 'd' -> stack = ['a', 'd']
#
# Step 3: char = 'c'
# Top of stack = 'd'. diff = |ord('d') - ord('c')| = 1 (Match!)
# Pop 'd' from stack -> stack = ['a']
#
# Step 4: char = 'b'
# Top of stack = 'a'. diff = |ord('a') - ord('b')| = 1 (Match!)
# Pop 'a' from stack -> stack = []
#
# Join list: "".join([]) -> ""
# Output: ""

# ==========================================
# Interview Explanation
# ==========================================
# Removing adjacent pairs and shifting remaining characters causes newly
# adjacent letters to potentially form new pairs, which is a classic stack
# pattern. I use a list as a stack and iterate left-to-right through the string.
# For each character, I check its ASCII difference with the top of the stack.
# If the difference is 1 or 25 (accounting for the circular 'a'-'z' wrap-around),
# I pop the stack; otherwise, I push the current character onto the stack.

# ==========================================
# Time Complexity
# ==========================================
# O(n) in the worst case, where n is the length of string `s`.
# Each character is pushed onto and popped from the stack at most once.

# ==========================================
# Space Complexity
# ==========================================
# O(n) auxiliary space in the worst case (when no characters are removed)
# to store characters in the stack.

# ==========================================
# Trick to Remember
# ==========================================
# Adjacent removals = Stack!
# Consecutive check (including circular 'a'-'z'): `abs(ord(top) - ord(char)) in (1, 25)`.