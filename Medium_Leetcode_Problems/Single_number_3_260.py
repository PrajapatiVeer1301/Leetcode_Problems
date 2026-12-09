# ==========================================
# Logic
# ==========================================
# - Compute the bitwise XOR of all elements in `nums` (`xor_all`). Because `x ^ x = 0`
#   and `x ^ 0 = x`, all duplicate numbers cancel out, leaving `xor_all = a ^ b`
#   (the XOR of the two unique numbers).
# - Find the rightmost set bit (`1`) in `xor_all` using `diff_bit = xor_all & -xor_all`.
#   Since `a` and `b` are distinct, they differ at this bit position (one has `1`,
#   the other has `0`).
# - Partition all numbers in `nums` into two groups based on whether `diff_bit` is
#   set (`num & diff_bit`) or not, and XOR the numbers within each group.
# - Duplicate numbers fall into the same group and cancel out, isolating `num1`
#   and `num2` in their respective groups.
# - Return `[num1, num2]`.

# ==========================================
# Algorithm
# ==========================================
# 1. Initialize `xor_all = 0`.
# 2. Loop through each `num` in `nums`:
#    a. Set `xor_all ^= num`.
# 3. Isolate the rightmost set bit: `diff_bit = xor_all & -xor_all`.
# 4. Initialize `num1 = 0` and `num2 = 0`.
# 5. Loop through each `num` in `nums`:
#    a. If `num & diff_bit`, set `num1 ^= num`.
#    b. Else, set `num2 ^= num`.
# 6. Return `[num1, num2]`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def singleNumber(self, nums: list[int]) -> list[int]:
        # 1. XOR all elements -> duplicates cancel out, leaving a ^ b
        xor_all = 0
        for num in nums:
            xor_all ^= num

        # 2. Find the rightmost set bit where the two unique numbers differ
        diff_bit = xor_all & -xor_all

        # 3. Partition numbers into two groups using diff_bit and XOR each group
        num1 = 0
        num2 = 0
        for num in nums:
            if num & diff_bit:
                num1 ^= num
            else:
                num2 ^= num

        return [num1, num2]

# ==========================================
# Dry Run
# ==========================================
# Input: nums = [1, 2, 1, 3, 2, 5]
#
# Step 1: XOR all numbers
# xor_all = 1 ^ 2 ^ 1 ^ 3 ^ 2 ^ 5
#         = (1 ^ 1) ^ (2 ^ 2) ^ (3 ^ 5)
#         = 0 ^ 0 ^ (011 ^ 101)
#         = 110 (binary) = 6
#
# Step 2: Find rightmost set bit
# xor_all  =  6 -> 0110
# -xor_all = -6 -> 1010 (two's complement)
# diff_bit = 6 & -6 = 0010 (binary) = 2
#
# Step 3: Partition into two groups based on bit 2 (`num & 2`)
# - Group 1 (bit 2 is 1): [2, 3, 2]
#   num1 = 2 ^ 3 ^ 2 = 3
# - Group 2 (bit 2 is 0): [1, 1, 5]
#   num2 = 1 ^ 1 ^ 5 = 5
#
# Output: [3, 5]

# ==========================================
# Interview Explanation
# ==========================================
# XORing all elements eliminates every number that appears twice, leaving
# `xor_all = a ^ b`, the XOR of the two unique numbers. Since `a` and `b` are
# different, `xor_all` has at least one set bit. By isolating the rightmost set
# bit via `xor_all & -xor_all`, we get a mask that distinguishes `a` from `b`.
# Splitting the array into two buckets based on whether that bit is set ensures
# `a` and `b` land in separate buckets while every duplicate pair lands in the
# same bucket and cancels out, yielding both unique numbers in O(n) time and
# O(1) space.

# ==========================================
# Time Complexity
# ==========================================
# O(n) where n is the length of `nums`.
# The array is traversed twice in linear time.

# ==========================================
# Space Complexity
# ==========================================
# O(1) auxiliary space, using only a fixed number of integer variables.

# ==========================================
# Trick to Remember
# ==========================================
# XOR all (`a ^ b`) -> Isolate rightmost differing bit (`xor_all & -xor_all`) ->
# Split into two XOR buckets!