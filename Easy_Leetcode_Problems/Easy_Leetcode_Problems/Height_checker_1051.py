# ==========================================
# Logic
# ==========================================
# - Create a sorted copy of `heights` named `expected` to represent the required
#   non-decreasing order of student heights.
# - Initialize a counter `mismatch = 0` to count indices where students are out of order.
# - Iterate through both `heights` and `expected` simultaneously using `zip`.
# - Compare each pair `(h, e)` at the same index; if `h != e`, increment `mismatch`.
# - Return the final `mismatch` count.

# ==========================================
# Algorithm
# ==========================================
# 1. Create `expected = sorted(heights)`.
# 2. Initialize `mismatch = 0`.
# 3. Loop through each pair `(h, e)` in `zip(heights, expected)`:
#    a. If `h != e`, increment `mismatch` by 1.
# 4. Return `mismatch`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def heightChecker(self, heights: list[int]) -> int:
        # Create the expected non-decreasing ordering of heights
        expected = sorted(heights)
        mismatch = 0

        # Compare current order with expected order at every index
        for h, e in zip(heights, expected):
            if h != e:
                mismatch += 1

        return mismatch

# ==========================================
# Dry Run
# ==========================================
# Input: heights = [1, 1, 4, 2, 1, 3]
#
# Step 1: Sort `heights` to get `expected`
# heights  = [1, 1, 4, 2, 1, 3]
# expected = [1, 1, 1, 2, 3, 4]
# mismatch = 0
#
# Step 2: Compare index by index
# - Index 0: 1 == 1 -> Match    (mismatch = 0)
# - Index 1: 1 == 1 -> Match    (mismatch = 0)
# - Index 2: 4 != 1 -> Mismatch (mismatch = 1)
# - Index 3: 2 == 2 -> Match    (mismatch = 1)
# - Index 4: 1 != 3 -> Mismatch (mismatch = 2)
# - Index 5: 3 != 4 -> Mismatch (mismatch = 3)
#
# Output: 3

# ==========================================
# Interview Explanation
# ==========================================
# The problem asks how many elements are not in their sorted positions.
# First, I create a sorted copy of the input array to represent the expected
# order. Then, I iterate through both the original array and the sorted copy
# simultaneously, counting how many indices have differing values. Finally,
# I return that total count. (Note: Since constraints limit heights to 1..100,
# Counting Sort can also optimize this to O(n) time).

# ==========================================
# Time Complexity
# ==========================================
# O(n log n) in the worst case, where n is the length of `heights`,
# dominated by Timsort when creating `expected = sorted(heights)`.

# ==========================================
# Space Complexity
# ==========================================
# O(n) auxiliary space to store the sorted `expected` list.

# ==========================================
# Trick to Remember
# ==========================================
# `expected = sorted(heights)` -> Compare `heights[i] != expected[i]` -> Count mismatches!