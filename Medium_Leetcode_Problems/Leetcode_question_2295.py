# ==========================================
# Logic
# ==========================================
# - Build a hash map (dictionary) `pos` that maps each distinct number in `nums`
#   to its current index: `{num: index}`.
# - Iterate through each `[old_val, new_val]` pair in `operations`:
#   - Look up the index `idx` of `old_val` in `pos` in O(1) time.
#   - Replace `nums[idx]` with `new_val`.
#   - Remove `old_val` from `pos` and insert `new_val` pointing to `idx`.
# - Return the updated `nums` list after all operations complete.

# ==========================================
# Algorithm
# ==========================================
# 1. Create a dictionary `pos = {num: i for i, num in enumerate(nums)}`.
# 2. Loop through each `old_val, new_val` in `operations`:
#    a. Set `idx = pos[old_val]`.
#    b. Update `nums[idx] = new_val`.
#    c. Delete `pos[old_val]`.
#    d. Set `pos[new_val] = idx`.
# 3. Return `nums`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def arrayChange(self, nums: list[int], operations: list[list[int]]) -> list[int]:
        # Map each distinct element to its current index
        pos = {num: i for i, num in enumerate(nums)}

        # Apply each replacement operation in O(1) time
        for old_val, new_val in operations:
            idx = pos[old_val]
            nums[idx] = new_val

            del pos[old_val]
            pos[new_val] = idx

        return nums

# ==========================================
# Dry Run
# ==========================================
# Input: nums = [1, 2, 4, 6], operations = [[1, 3], [4, 7], [6, 1]]
#
# Step 1: Build index map `pos`
# pos = {1: 0, 2: 1, 4: 2, 6: 3}
#
# Step 2: Process operations
# - Operation [1, 3]:
#   idx = pos[1] = 0 -> nums[0] = 3 -> nums = [3, 2, 4, 6]
#   del pos[1], pos[3] = 0 -> pos = {2: 1, 4: 2, 6: 3, 3: 0}
#
# - Operation [4, 7]:
#   idx = pos[4] = 2 -> nums[2] = 7 -> nums = [3, 2, 7, 6]
#   del pos[4], pos[7] = 2 -> pos = {2: 1, 6: 3, 3: 0, 7: 2}
#
# - Operation [6, 1]:
#   idx = pos[6] = 3 -> nums[3] = 1 -> nums = [3, 2, 7, 1]
#   del pos[6], pos[1] = 3 -> pos = {2: 1, 3: 0, 7: 2, 1: 3}
#
# Output: [3, 2, 7, 1]

# ==========================================
# Interview Explanation
# ==========================================
# Searching the array linearly for every replacement would take O(n * m) time.
# Since all elements in `nums` remain distinct after every operation, we can
# store each value's current index in a hash map. For each operation, we look
# up the index of `old_val` in O(1) time, update `nums[idx]` in-place, and
# update the hash map to map `new_val` to that same index. This reduces the
# overall runtime to O(n + m).

# ==========================================
# Time Complexity
# ==========================================
# O(n + m) where n is the length of `nums` (building the initial dictionary)
# and m is the length of `operations` (each lookup and update takes O(1) average time).

# ==========================================
# Space Complexity
# ==========================================
# O(n) auxiliary space to store the `pos` hash map of n distinct elements.

# ==========================================
# Trick to Remember
# ==========================================
# Distinct elements + fast value-to-index lookup = Hash Map `{value: index}`!
# Update `nums[idx]`, delete `old_val`, and map `new_val -> idx`.