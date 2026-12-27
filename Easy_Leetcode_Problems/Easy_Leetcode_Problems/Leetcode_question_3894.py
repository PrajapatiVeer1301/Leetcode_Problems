# ==========================================
# Logic
# ==========================================
# - Check the value of `timer` against the three given conditions using
#   simple `if - elif - else` statements:
#   - `timer == 0` -> "Green"
#   - `timer == 30` -> "Orange"
#   - `30 < timer <= 90` -> "Red"
#   - Otherwise -> "Invalid"

# ==========================================
# Algorithm
# ==========================================
# 1. If `timer == 0`, return `"Green"`.
# 2. Else if `timer == 30`, return `"Orange"`.
# 3. Else if `30 < timer <= 90`, return `"Red"`.
# 4. Else, return `"Invalid"`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def trafficSignal(self, timer: int) -> str:
        if timer == 0:
            return "Green"
        elif timer == 30:
            return "Orange"
        elif 30 < timer <= 90:
            return "Red"
        else:
            return "Invalid"

# ==========================================
# Dry Run
# ==========================================
# Example 1: timer = 60
# - 60 == 0? False
# - 60 == 30? False
# - 30 < 60 <= 90? True -> returns "Red"
#
# Example 2: timer = 5
# - 5 == 0? False
# - 5 == 30? False
# - 30 < 5 <= 90? False
# - Hits else -> returns "Invalid"

# ==========================================
# Interview Explanation
# ==========================================
# This is a straightforward conditional branching problem. I evaluate the
# exact timer values (`0` and `30`) and the range (`30 < timer <= 90`) using
# an `if-elif-else` chain, returning `"Invalid"` for any input that does
# not match those rules.

# ==========================================
# Time Complexity
# ==========================================
# O(1) — Only constant-time conditional checks are performed.

# ==========================================
# Space Complexity
# ==========================================
# O(1) — No extra memory is used.

# ==========================================
# Trick to Remember
# ==========================================
# 0 -> Green | 30 -> Orange | 31..90 -> Red | Else -> Invalid