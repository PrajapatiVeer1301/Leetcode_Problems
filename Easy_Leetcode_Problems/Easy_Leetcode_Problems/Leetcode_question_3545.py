# ==========================================
# Logic
# ==========================================
# - Count the frequency of each character in string `s` using `Counter(s)`.
# - If the number of distinct characters (`len(freq)`) is already `<= k`,
#   no deletions are required, so return `0`.
# - Otherwise, we need to completely eliminate `to_remove = len(freq) - k`
#   distinct characters.
# - Greedy strategy: To minimize total deletions, sort the frequencies in
#   ascending order and sum the smallest `to_remove` frequencies.

# ==========================================
# Algorithm
# ==========================================
# 1. Count character frequencies using `freq = Counter(s)`.
# 2. If `len(freq) <= k`, return `0`.
# 3. Sort frequencies in ascending order: `counts = sorted(freq.values())`.
# 4. Calculate `to_remove = len(counts) - k`.
# 5. Return `sum(counts[:to_remove])`.

# ==========================================
# Python Code
# ==========================================
from collections import Counter

class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        # Count frequency of each character
        freq = Counter(s)

        # If distinct characters are already at most k, no deletions needed
        if len(freq) <= k:
            return 0

        # Sort frequencies in ascending order (greedy: remove least frequent first)
        counts = sorted(freq.values())

        # Number of distinct characters we must completely remove
        to_remove = len(counts) - k

        # Sum the smallest 'to_remove' frequencies
        return sum(counts[:to_remove])

# ==========================================
# Dry Run
# ==========================================
# Example 3: s = "yyyzz", k = 1
#
# 1. freq = Counter({'y': 3, 'z': 2})
# 2. len(freq) (2) > k (1) -> proceed
# 3. counts = sorted([3, 2]) -> [2, 3]
# 4. to_remove = 2 - 1 = 1
# 5. sum(counts[:1]) = sum([2]) = 2
#
# Output: 2

# ==========================================
# Interview Explanation
# ==========================================
# To reduce the number of distinct characters to at most `k` with the fewest
# deletions, we use a greedy approach: keep the `k` most frequent characters
# and completely delete the rest. Using `Counter`, we count each character's
# occurrences, sort the frequencies in ascending order, and sum the smallest
# `distinct_count - k` frequencies.

# ==========================================
# Time Complexity
# ==========================================
# O(n + m log m) where n is the length of `s` and m is the number of distinct
# characters (at most 26, so sorting takes essentially O(1) time).

# ==========================================
# Space Complexity
# ==========================================
# O(m) auxiliary space for the Counter and sorted list (at most 26 elements,
# which is O(1) for lowercase English letters).

# ==========================================
# Trick to Remember
# ==========================================
# `Counter(s)` -> `sorted(freq.values())` ->
# `sum(counts[:len(counts) - k])`!