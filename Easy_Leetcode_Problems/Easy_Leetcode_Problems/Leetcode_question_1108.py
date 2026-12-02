# ==========================================
# Logic
# ==========================================
# - Create an empty list `result` to store characters/segments efficiently.
# - Iterate through each character of the input `address` string.
# - If the character is a period '.', append "[.]" to `result`.
# - Otherwise, append the character as it is.
# - Join all elements in `result` into a single string and return it.
# (Alternatively, use Python's built-in `address.replace(".", "[.]")`).

# ==========================================
# Algorithm
# ==========================================
# 1. Initialize an empty list `result = []`.
# 2. Loop through each character `char` in `address`:
#    a. If `char == "."`, append `"[.]"` to `result`.
#    b. Else, append `char` to `result`.
# 3. Return `"".join(result)`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def defangIPaddr(self, address: str) -> str:
        result = []

        for char in address:
            if char == ".":
                # Replace period with "[.]"
                result.append("[.]")
            else:
                # Keep digits unchanged
                result.append(char)

        return "".join(result)

# ==========================================
# Dry Run
# ==========================================
# Input: address = "1.1.1.1"
# result = []
#
# Step 1: char = '1' -> Not '.' -> result = ['1']
# Step 2: char = '.' -> Is '.'  -> result = ['1', '[.]']
# Step 3: char = '1' -> Not '.' -> result = ['1', '[.]', '1']
# Step 4: char = '.' -> Is '.'  -> result = ['1', '[.]', '1', '[.]']
# Step 5: char = '1' -> Not '.' -> result = ['1', '[.]', '1', '[.]', '1']
# Step 6: char = '.' -> Is '.'  -> result = ['1', '[.]', '1', '[.]', '1', '[.]']
# Step 7: char = '1' -> Not '.' -> result = ['1', '[.]', '1', '[.]', '1', '[.]', '1']
#
# Join list: "".join(result) -> "1[.]1[.]1[.]1"
# Output: "1[.]1[.]1[.]1"

# ==========================================
# Interview Explanation
# ==========================================
# Since strings in Python are immutable, concatenating inside a loop creates
# new string objects repeatedly. Instead, I collect the parts in a list and
# join them at the end in linear time. I iterate over each character in the
# IP address, appending "[.]" whenever I encounter a dot and keeping digits
# unchanged.

# ==========================================
# Time Complexity
# ==========================================
# O(n) where n is the length of the string `address`.
# (Since a valid IPv4 address has at most 15 characters, this effectively
# runs in O(1) constant time).

# ==========================================
# Space Complexity
# ==========================================
# O(n) for the list storing the segments (effectively O(1) due to the fixed
# maximum length of an IPv4 address).

# ==========================================
# Trick to Remember
# ==========================================
# Build a list -> if `char == "."` append `"[.]"`, else append `char` -> `"".join(result)`.