# ==========================================
# Logic
# ==========================================
# - We need to find the sum of `(max - min)` for every contiguous subarray.
# - Outer loop (`i`): picks the starting index of the subarray.
#   - Initialize `min_val = nums[i]` and `max_val = nums[i]`.
# - Inner loop (`j`): expands the subarray to the right (`j = i` to `n - 1`).
#   - Update `min_val = min(min_val, nums[j])`.
#   - Update `max_val = max(max_val, nums[j])`.
#   - Add `(max_val - min_val)` to `total_sum`.
# - Return `total_sum`.

# ==========================================
# Algorithm
# ==========================================
# 1. Initialize `total_sum = 0` and `n = len(nums)`.
# 2. Loop `i` from `0` to `n - 1`:
#    a. Set `min_val = nums[i]` and `max_val = nums[i]`.
#    b. Loop `j` from `i` to `n - 1`:
#       - `min_val = min(min_val, nums[j])`
#       - `max_val = max(max_val, nums[j])`
#       - `total_sum += max_val - min_val`
# 3. Return `total_sum`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def subArrayRanges(self, nums: list[int]) -> int:
        total_sum = 0
        n = len(nums)

        # Outer loop picks the starting index of the subarray
        for i in range(n):
            min_val = nums[i]
            max_val = nums[i]

            # Inner loop expands the subarray to the right
            for j in range(i, n):
                min_val = min(min_val, nums[j])
                max_val = max(max_val, nums[j])

                # Add current subarray's range to total sum
                total_sum += max_val - min_val

        return total_sum

# ==========================================
# Dry Run
# ==========================================
# Input: nums = [1, 2, 3]
# total_sum = 0
#
# i = 0:
# - j = 0 -> [1]:       min=1, max=1 -> range=0 -> total_sum=0
# - j = 1 -> [1, 2]:    min=1, max=2 -> range=1 -> total_sum=1
# - j = 2 -> [1, 2, 3]: min=1, max=3 -> range=2 -> total_sum=3
#
# i = 1:
# - j = 1 -> [2]:       min=2, max=2 -> range=0 -> total_sum=3
# - j = 2 -> [2, 3]:    min=2, max=3 -> range=1 -> total_sum=4
#
# i = 2:
# - j = 2 -> [3]:       min=3, max=3 -> range=0 -> total_sum=4
#
# Output: 4

# ==========================================
# Interview Explanation
# ==========================================
# Given `nums.length <= 1000`, an O(n^2) nested loop solution is simple,
# readable, and runs comfortably within time limits. By keeping running
# `min_val` and `max_val` variables as the inner loop expands the subarray,
# we compute each subarray's range in O(1) time instead of rescanning it.
# Python integers automatically handle arbitrarily large values, so overflow
# is not a concern here.

# ==========================================
# Time Complexity
# ==========================================
# O(n^2) where n is the length of `nums` (two nested loops).

# ==========================================
# Space Complexity
# ==========================================
# O(1) auxiliary space — only a few scalar variables are used.

# ==========================================
# Trick to Remember
# ==========================================
# `total_sum = 0` -> Two loops (`i`, `j = i`) ->
# Track running `min_val` & `max_val` -> `total_sum += max_val - min_val`!