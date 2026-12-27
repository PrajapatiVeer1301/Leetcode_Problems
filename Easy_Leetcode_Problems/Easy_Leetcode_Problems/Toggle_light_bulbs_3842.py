# ==========================================
# Logic
# ==========================================
# - Track the bulbs that are currently ON using a `set()`.
# - Iterate through each bulb number `b` in the `bulbs` list:
#   - If `b` is already in `on_bulbs` (currently ON), remove it (switch OFF).
#   - Otherwise (currently OFF), add it (switch ON).
# - Return `sorted(on_bulbs)` so the final list of ON bulbs is in ascending order.

# ==========================================
# Algorithm
# ==========================================
# 1. Create an empty set: `on_bulbs = set()`.
# 2. Loop through each `b` in `bulbs`:
#    a. If `b in on_bulbs`, call `on_bulbs.remove(b)`.
#    b. Else, call `on_bulbs.add(b)`.
# 3. Return `sorted(on_bulbs)`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        on_bulbs = set()

        for b in bulbs:
            # If bulb is ON, switch it OFF; otherwise, switch it ON
            if b in on_bulbs:
                on_bulbs.remove(b)
            else:
                on_bulbs.add(b)

        # Return the bulbs that are ON, sorted in ascending order
        return sorted(on_bulbs)

# ==========================================
# Dry Run
# ==========================================
# Example 1: bulbs = [10, 30, 20, 10]
# - b = 10: not in set -> add 10    -> on_bulbs = {10}
# - b = 30: not in set -> add 30    -> on_bulbs = {10, 30}
# - b = 20: not in set -> add 20    -> on_bulbs = {10, 30, 20}
# - b = 10: in set     -> remove 10 -> on_bulbs = {30, 20}
# - sorted(on_bulbs)                -> [20, 30]
#
# Output: [20, 30]

# ==========================================
# Interview Explanation
# ==========================================
# Since a bulb ends up ON only if it is toggled an odd number of times, I use
# a `set` to track the currently active bulbs. Whenever a bulb appears again
# in the array and is already in the set, I remove it; otherwise, I add it.
# At the end, `sorted(on_bulbs)` returns the remaining bulbs in ascending order.

# ==========================================
# Time Complexity
# ==========================================
# O(n log n) where n is the length of `bulbs` (due to `sorted()`).

# ==========================================
# Space Complexity
# ==========================================
# O(n) auxiliary space for the `on_bulbs` set and result list (at most 100 elements).

# ==========================================
# Trick to Remember
# ==========================================
# `if b in on_bulbs:` remove it -> `else:` add it -> `return sorted(on_bulbs)`!