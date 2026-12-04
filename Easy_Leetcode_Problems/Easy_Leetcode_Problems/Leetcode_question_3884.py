# ==========================================
# Logic
# ==========================================
# - Find the length `n` of the string `s`.
# - Iterate `i` from `0` up to `(n + 1) // 2` (since comparing `i` and `n - i - 1`
#   is symmetric around the middle of the string).
# - For each index `i`, check if the character from the start `s[i]` matches
#   the corresponding character from the end `s[n - i - 1]`.
# - Because we scan from left to right starting at 0, the very first match
#   found is guaranteed to be the smallest index; return `i` immediately.
# - If the loop finishes without any match, return -1.

# ==========================================
# Algorithm
# ==========================================
# 1. Set `n = len(s)`.
# 2. Loop `i` from `0` to `(n + 1) // 2 - 1`:
#    a. If `s[i] == s[n - i - 1]`, return `i`.
# 3. Return `-1`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def firstMatchingIndex(self, s: str) -> int:
        n = len(s)

        # Only need to check up to the middle element (inclusive for odd lengths)
        for i in range((n + 1) // 2):
            if s[i] == s[n - i - 1]:
                # First match from the left is guaranteed to be the smallest index
                return i

        return -1

# ==========================================
# Dry Run
# ==========================================
# Input: s = "abcacbd"
# n = 7
# Loop range: (7 + 1) // 2 = 4 -> i = 0, 1, 2, 3
#
# Step 1: i = 0
# Compare s[0] ('a') and s[7 - 0 - 1] = s[6] ('d')
# 'a' == 'd' -> False
#
# Step 2: i = 1
# Compare s[1] ('b') and s[7 - 1 - 1] = s[5] ('b')
# 'b' == 'b' -> True!
# Immediately return 1.
#
# Output: 1

# ==========================================
# Interview Explanation
# ==========================================
# Since we want the smallest index `i` where `s[i]` equals its mirror position
# `s[n - i - 1]`, we can iterate from `0` up to the midpoint of the string.
# Checking beyond the midpoint is redundant because the pairs simply repeat
# in reverse. As soon as we find the first matching pair, we return `i`
# immediately, guaranteeing the minimum index. If no pair matches, we return -1.

# ==========================================
# Time Complexity
# ==========================================
# O(n) in the worst case, where n is the length of string `s`.
# Specifically, it performs at most ceil(n / 2) character comparisons.

# ==========================================
# Space Complexity
# ==========================================
# O(1) auxiliary space, as only a loop variable and string length are stored.

# ==========================================
# Trick to Remember
# ==========================================
# Scan from `0` to midpoint -> Check `s[i] == s[n - i - 1]` -> Return first hit!