# ==========================================
# Logic
# ==========================================
# - Count the frequency of every element in `arr1` using a hash map (Counter).
# - Create an empty list `result` to store the sorted elements.
# - Iterate through each element `num` in `arr2`:
#   - Append `num` to `result` as many times as it appears in `arr1`.
#   - Remove `num` from the frequency map so we know it has been processed.
# - Sort the remaining keys in the frequency map (elements not in `arr2`) in ascending order.
# - Append each remaining element to `result` according to its frequency.
# - Return `result`.

# ==========================================
# Algorithm
# ==========================================
# 1. Create a frequency map `count = Counter(arr1)` and an empty list `result = []`.
# 2. Loop through each `num` in `arr2`:
#    a. Extend `result` with `[num] * count[num]`.
#    b. Delete `count[num]` from the map.
# 3. Loop through `sorted(count.keys())`:
#    a. Extend `result` with `[num] * count[num]`.
# 4. Return `result`.

# ==========================================
# Python Code
# ==========================================
from collections import Counter

class Solution:
    def relativeSortArray(self, arr1: list[int], arr2: list[int]) -> list[int]:
        # Count occurrences of each number in arr1
        count = Counter(arr1)
        result = []

        # 1. Add elements present in arr2 in their exact relative order
        for num in arr2:
            result.extend([num] * count[num])
            del count[num]  # Remove processed element

        # 2. Add remaining elements (not in arr2) in ascending order
        for num in sorted(count.keys()):
            result.extend([num] * count[num])

        return result

# ==========================================
# Dry Run
# ==========================================
# Input: arr1 = [2, 3, 1, 3, 2, 4, 6, 7, 9, 2, 19], arr2 = [2, 1, 4, 3, 9, 6]
#
# Step 1: Build frequency map `count` from `arr1`
# count = {2: 3, 3: 2, 1: 1, 4: 1, 6: 1, 7: 1, 9: 1, 19: 1}
# result = []
#
# Step 2: Iterate through `arr2`
# - num = 2  -> result = [2, 2, 2], delete 2
# - num = 1  -> result = [2, 2, 2, 1], delete 1
# - num = 4  -> result = [2, 2, 2, 1, 4], delete 4
# - num = 3  -> result = [2, 2, 2, 1, 4, 3, 3], delete 3
# - num = 9  -> result = [2, 2, 2, 1, 4, 3, 3, 9], delete 9
# - num = 6  -> result = [2, 2, 2, 1, 4, 3, 3, 9, 6], delete 6
#
# Remaining in `count`: {7: 1, 19: 1}
#
# Step 3: Sort remaining keys -> [7, 19]
# - num = 7  -> result = [2, 2, 2, 1, 4, 3, 3, 9, 6, 7]
# - num = 19 -> result = [2, 2, 2, 1, 4, 3, 3, 9, 6, 7, 19]
#
# Output: [2, 2, 2, 1, 4, 3, 3, 9, 6, 7, 19]

# ==========================================
# Interview Explanation
# ==========================================
# I use a hash map to count the frequency of every element in `arr1`.
# First, I iterate through `arr2` and append each element to the result list
# based on its recorded frequency in `arr1`, removing it from the map once
# added. Then, the remaining keys in the map represent elements absent from
# `arr2`. I sort those remaining keys in ascending order and append them
# according to their counts.

# ==========================================
# Time Complexity
# ==========================================
# O(n + m + k log k) where:
# - n is the length of arr1 (building the frequency map and result).
# - m is the length of arr2 (iterating through arr2).
# - k is the number of unique elements in arr1 not present in arr2 (sorting).

# ==========================================
# Space Complexity
# ==========================================
# O(n) auxiliary space to store the frequency map and the output list.

# ==========================================
# Trick to Remember
# ==========================================
# Count `arr1` -> Drain `arr2` order first -> Sort leftovers in ascending order.