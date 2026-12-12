# ==========================================
# Logic
# ==========================================
# - Sort `nums` in ascending order so the smallest and largest values are at
#   the two ends of the list.
# - Since we can replace one element with any integer in [-100000, 100000]
#   (and `len(nums) >= 3`, leaving at least one untouched element to replace),
#   we maximize the product of two untouched elements multiplied by either
#   +100000 or -100000.
# - There are only three candidate pairs to check:
#   1. Two largest elements (`nums[-1] * nums[-2]`) multiplied by `100000`
#      (optimal when both are positive).
#   2. Two smallest elements (`nums[0] * nums[1]`) multiplied by `100000`
#      (optimal when both are negative, since negative * negative = positive).
#   3. Smallest and largest elements (`nums[0] * nums[-1]`) multiplied by `-100000`
#      (optimal when one is negative and one is positive, flipping the negative
#      product into a large positive product).
# - Return the maximum of these three candidates.

# ==========================================
# Algorithm
# ==========================================
# 1. Sort `nums` in-place using `nums.sort()`.
# 2. Define `LIMIT = 100000`.
# 3. Compute `case1 = nums[-1] * nums[-2] * LIMIT`.
# 4. Compute `case2 = nums[0] * nums[1] * LIMIT`.
# 5. Compute `case3 = nums[0] * nums[-1] * (-LIMIT)`.
# 6. Return `max(case1, case2, case3)`.

# ==========================================
# Python Code
# ==========================================
from typing import List

class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        nums.sort()
        LIMIT = 100000  # 10^5

        # Case 1: Two largest elements * 100000
        case1 = nums[-1] * nums[-2] * LIMIT

        # Case 2: Two smallest (negative) elements * 100000
        case2 = nums[0] * nums[1] * LIMIT

        # Case 3: Smallest and largest elements * (-100000)
        case3 = nums[0] * nums[-1] * (-LIMIT)

        return max(case1, case2, case3)

# ==========================================
# Dry Run
# ==========================================
# Input: nums = [-5, 7, 0]
#
# Step 1: Sort `nums`
# nums = [-5, 0, 7], LIMIT = 100000
#
# Step 2: Evaluate the 3 cases
# - case1 = nums[-1] * nums[-2] * 100000  = 7 * 0 * 100000      = 0
# - case2 = nums[0] * nums[1] * 100000    = (-5) * 0 * 100000   = 0
# - case3 = nums[0] * nums[-1] * -100000  = (-5) * 7 * -100000  = 3500000
#
# Step 3: Take maximum
# max(0, 0, 3500000) = 3500000
#
# Output: 3500000

# ==========================================
# Interview Explanation
# ==========================================
# Because we can replace one element with any value in [-10^5, 10^5], we can
# set that replaced element to either +10^5 or -10^5 to maximize the product
# with two remaining elements. After sorting the list, the maximum product of
# two untouched elements is achieved either by the two largest numbers
# (multiplied by +10^5), the two smallest negative numbers (multiplied by +10^5),
# or the extreme min and max numbers (multiplied by -10^5 if they have opposite
# signs). Python handles arbitrarily large integers natively, so evaluating these
# three boundary cases gives the optimal answer directly without overflow.

# ==========================================
# Time Complexity
# ==========================================
# O(n log n) where n is the length of `nums`, dominated by `nums.sort()`.
# (Can be optimized to O(n) by tracking only the top 2 maximums and bottom 2 minimums).

# ==========================================
# Space Complexity
# ==========================================
# O(n) auxiliary space in the worst case used internally by Python's Timsort.

# ==========================================
# Trick to Remember
# ==========================================
# Sort `nums` -> Compare 3 products:
# 1) `nums[-1] * nums[-2] * 10^5`
# 2) `nums[0] * nums[1] * 10^5`
# 3) `nums[0] * nums[-1] * (-10^5)`