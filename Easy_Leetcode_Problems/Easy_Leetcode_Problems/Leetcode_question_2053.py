# ==========================================
# Logic
# ==========================================
# - A string is "distinct" if it appears exactly once in `arr`.
# - First, count the frequency of every string using `collections.Counter`.
# - Second, iterate through `arr` again in its original order:
#   - If a string has a frequency of 1, decrement `k`.
#   - As soon as `k == 0`, return that string.
# - If the loop finishes without `k` reaching 0, return `""`.

# ==========================================
# Algorithm
# ==========================================
# 1. Create `count = Counter(arr)`.
# 2. For each `s` in `arr`:
#    a. If `count[s] == 1`:
#       i. Decrement `k -= 1`.
#       ii. If `k == 0`, return `s`.
# 3. Return `""`.

# ==========================================
# Python Code
# ==========================================
from collections import Counter

class Solution:
    def kthDistinct(self, arr: list[str], k: int) -> str:
        # Step 1: Count the frequency of each string
        count = Counter(arr)

        # Step 2: Find the kth distinct string in original order
        for s in arr:
            if count[s] == 1:
                k -= 1
                if k == 0:
                    return s

        # Fewer than k distinct strings exist
        return ""

# ==========================================
# Dry Run
# ==========================================
# Example 1: arr = ["d", "b", "c", "b", "c", "a"], k = 2
# count = {"d": 1, "b": 2, "c": 2, "a": 1}
# - s = "d": count == 1 -> k becomes 1
# - s = "b": count == 2 -> skip
# - s = "c": count == 2 -> skip
# - s = "b": count == 2 -> skip
# - s = "c": count == 2 -> skip
# - s = "a": count == 1 -> k becomes 0 -> return "a"
#
# Output: "a"

# ==========================================
# Interview Explanation
# ==========================================
# To find the kth distinct string while preserving the original array order,
# I use a two-pass approach with a frequency map (`Counter`). In the first pass,
# I record the count of each string. In the second pass, I traverse `arr` again
# and decrement `k` every time I encounter a string with a count of `1`. The
# moment `k` hits `0`, I return that string; otherwise, I return `""`.

# ==========================================
# Time Complexity
# ==========================================
# O(n) — Two linear passes over `arr` (where n is the length of `arr`).

# ==========================================
# Space Complexity
# ==========================================
# O(n) — Auxiliary space for the `Counter` dictionary storing string frequencies.

# ==========================================
# Trick to Remember
# ==========================================
# Count with `Counter(arr)` -> loop `arr` in order -> if `count[s] == 1`, `k -= 1` -> `k == 0` return `s`!