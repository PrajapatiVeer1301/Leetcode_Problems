# ==========================================
# Logic
# ==========================================
# - Initialize an empty string `current = ""` (or a list `parts = []` to avoid
#   repeated string allocations in general cases).
# - Iterate through each `word` in `words` in order:
#   - Append `word` to `current`.
#   - If `len(current) == len(s)`, return `current == s` directly (since
#     appending any more words would exceed `len(s)`).
#   - If `len(current) > len(s)`, return `False` immediately because `s` cannot
#     be formed by concatenating more words.
# - If the loop finishes and `len(current)` is still less than `len(s)`,
#   return `False`.

# ==========================================
# Algorithm
# ==========================================
# 1. Initialize `current = ""`.
# 2. For each `word` in `words`:
#    a. Set `current += word`.
#    b. If `len(current) == len(s)`:
#       - Return `current == s`.
#    c. If `len(current) > len(s)`:
#       - Return `False`.
# 3. Return `False`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def isPrefixString(self, s: str, words: list[str]) -> bool:
        current = ""

        for word in words:
            current += word

            # If lengths match, check exact equality right away
            if len(current) == len(s):
                return current == s

            # If length exceeds s, s cannot be a prefix string of words
            if len(current) > len(s):
                return False

        return False

# ==========================================
# Dry Run
# ==========================================
# Example 1: s = "iloveleetcode", words = ["i", "love", "leetcode", "apples"]
# len(s) = 13
#
# - word = "i"        -> current = "i"             (length 1 < 13)
# - word = "love"     -> current = "ilove"         (length 5 < 13)
# - word = "leetcode" -> current = "iloveleetcode" (length 13 == 13)
#   "iloveleetcode" == "iloveleetcode" -> True!
#
# Output: True
#
# Example 2: s = "iloveleetcode", words = ["apples", "i", "love", "leetcode"]
# - word = "apples"   -> current = "apples"        (length 6 < 13)
# - word = "i"        -> current = "applesi"       (length 7 < 13)
# - word = "love"     -> current = "applesilove"   (length 11 < 13)
# - word = "leetcode" -> current = "applesiloveleetcode" (length 19 > 13) -> return False!

# ==========================================
# Interview Explanation
# ==========================================
# A valid prefix string must match the exact concatenation of the first `k`
# elements of `words`. As we concatenate each word into `current`, we compare
# its length against `len(s)`. The moment `len(current) == len(s)`, we check
# equality once and return; if it exceeds `len(s)`, we stop early and return
# `False`. This avoids unnecessary comparisons and skips trailing words.

# ==========================================
# Time Complexity
# ==========================================
# O(n) where n is the length of `s` (plus at most the length of the single word
# that reaches or exceeds `n`). Early stopping ensures trailing words are skipped.

# ==========================================
# Space Complexity
# ==========================================
# O(n) auxiliary space to store `current` (up to `len(s)` characters plus at
# most one overflowing word).

# ==========================================
# Trick to Remember
# ==========================================
# `current = ""` -> append each `word` ->
# `if len(current) == len(s): return current == s`
# `if len(current) > len(s): return False`