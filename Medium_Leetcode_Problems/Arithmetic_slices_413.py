# ==========================================
# Logic
# ==========================================
# - Check if the length `n` of `nums` is less than 3; if so, return 0 because an
#   arithmetic subarray requires at least three elements.
# - Initialize `total_slices = 0` to store the overall count and `current = 0` to
#   track the number of new arithmetic subarrays ending at the current index `i`.
# - Iterate `i` from `2` to `n - 1`:
#   - Check if the consecutive differences match: `nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]`.
#   - If they match, the arithmetic sequence extends by one element, creating `current + 1`
#     new arithmetic subarrays ending at `i`. Increment `current` by 1 and add it to `total_slices`.
#   - If they do not match, the streak is broken; reset `current = 0`.
# - Return `total_slices`.

# ==========================================
# Algorithm
# ==========================================
# 1. Set `n = len(nums)`. If `n < 3`, return `0`.
# 2. Initialize `total_slices = 0` and `current = 0`.
# 3. Loop `i` from `2` to `n - 1`:
#    a. If `nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]`:
#       - Increment `current` by 1.
#       - Add `current` to `total_slices`.
#    b. Else:
#       - Reset `current = 0`.
# 4. Return `total_slices`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def numberOfArithmeticSlices(self, nums: list[int]) -> int:
        n = len(nums)
        if n < 3:
            return 0

        total_slices = 0
        current = 0  # Number of arithmetic subarrays ending at index i

        for i in range(2, n):
            # Check if the last three elements share the same common difference
            if nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]:
                current += 1
                total_slices += current
            else:
                # Sequence broken; reset streak counter
                current = 0

        return total_slices

# ==========================================
# Dry Run
# ==========================================
# Input: nums = [1, 2, 3, 4]
# n = 4
# total_slices = 0, current = 0
#
# Step 1: i = 2 (elements: 1, 2, 3)
# nums[2] - nums[1] = 3 - 2 = 1
# nums[1] - nums[0] = 2 - 1 = 1
# Differences match -> current = 0 + 1 = 1 (new slice: [1, 2, 3])
# total_slices = 0 + 1 = 1
#
# Step 2: i = 3 (elements: 2, 3, 4)
# nums[3] - nums[2] = 4 - 3 = 1
# nums[2] - nums[1] = 3 - 2 = 1
# Differences match -> current = 1 + 1 = 2 (new slices: [2, 3, 4] and [1, 2, 3, 4])
# total_slices = 1 + 2 = 3
#
# Output: 3

# ==========================================
# Interview Explanation
# ==========================================
# Instead of checking all O(n^2) subarrays individually, I use a single-pass
# dynamic programming approach with O(1) space. Whenever three consecutive
# elements share the same difference, any arithmetic subarray ending at the
# previous index can be extended to the current index, plus we form one new
# subarray of length 3. Therefore, I maintain a running streak `current` that
# increments by 1 on each valid extension and adds to `total_slices`, resetting
# to 0 whenever the common difference changes.

# ==========================================
# Time Complexity
# ==========================================
# O(n) where n is the length of `nums`.
# The array is traversed once from index 2 to n - 1.

# ==========================================
# Space Complexity
# ==========================================
# O(1) auxiliary space, as only two integer counters (`total_slices` and
# `current`) are used.

# ==========================================
# Trick to Remember
# ==========================================
# Same difference (`nums[i] - nums[i-1] == nums[i-1] - nums[i-2]`) ->
# `current += 1` and `total += current`; otherwise reset `current = 0`.