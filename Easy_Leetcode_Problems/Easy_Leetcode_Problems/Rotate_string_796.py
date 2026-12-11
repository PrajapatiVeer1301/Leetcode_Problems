# ==========================================
# Logic
# ==========================================
# - First check if `s` and `goal` have the exact same length; if not, `s` can
#   never be rotated to form `goal`, so return `False`.
# - Concatenate `s` with itself (`s + s`). This doubled string contains every
#   possible left-shift rotation of `s` as a contiguous substring.
# - Check if `goal` exists as a substring inside `s + s` using `goal in (s + s)`.
# - Return the boolean result.

# ==========================================
# Algorithm
# ==========================================
# 1. If `len(s) != len(goal)`, return `False`.
# 2. Concatenate `doubled = s + s`.
# 3. Return `goal in doubled`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def rotateString(self, s: str, goal: str) -> bool:
        # Lengths must match, and any valid rotation of s will be a substring of s + s
        return len(s) == len(goal) and goal in (s + s)

# ==========================================
# Dry Run
# ==========================================
# Example 1: s = "abcde", goal = "cdeab"
# - Step 1: Check lengths -> len("abcde") (5) == len("cdeab") (5) -> True
# - Step 2: Concatenate s + s -> "abcdeabcde"
# - Step 3: Check if "cdeab" is inside "abcdeabcde":
#           "ab[cdeab]cde" -> Found!
# - Output: True
#
# Example 2: s = "abcde", goal = "abced"
# - Step 1: Check lengths -> 5 == 5 -> True
# - Step 2: Concatenate s + s -> "abcdeabcde"
# - Step 3: Check if "abced" is inside "abcdeabcde" -> Not found!
# - Output: False

# ==========================================
# Interview Explanation
# ==========================================
# Instead of simulating up to n shifts one by one, we can observe that
# concatenating `s` with itself (`s + s`) produces a string containing all
# possible cyclic rotations of `s` as substrings of length `n`. After verifying
# that `s` and `goal` have equal lengths (to prevent partial substring matches
# when `goal` is shorter), we simply check whether `goal` is a substring of `s + s`.

# ==========================================
# Time Complexity
# ==========================================
# O(n) where n is the length of string `s` (Python's `in` operator uses an
# optimized Boyer-Moore/Two-Way substring search algorithm running in linear time).

# ==========================================
# Space Complexity
# ==========================================
# O(n) auxiliary space to store the concatenated string `s + s` of length 2n.

# ==========================================
# Trick to Remember
# ==========================================
# Same length + `goal` inside `s + s` -> `len(s) == len(goal) and goal in (s + s)`.