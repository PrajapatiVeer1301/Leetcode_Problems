# ==========================================
# Logic
# ==========================================
# - Because all versions after a bad version are also bad, the versions form a
#   monotonic sequence `[False, False, ..., True, True]`.
# - Use Binary Search to minimize calls to `isBadVersion(version)`:
#   - Initialize two pointers: `left = 1` and `right = n`.
#   - Loop while `left < right`:
#     - Calculate `mid = left + (right - left) // 2` to find the middle version.
#     - If `isBadVersion(mid)` is `True`, `mid` could be the first bad version or
#       an earlier one exists to its left, so narrow the search to `right = mid`.
#     - If `isBadVersion(mid)` is `False`, `mid` and all versions before it are good,
#       so the first bad version must be after `mid`: set `left = mid + 1`.
# - When `left == right`, the search space converges on the first bad version; return `left`.

# ==========================================
# Algorithm
# ==========================================
# 1. Initialize `left = 1` and `right = n`.
# 2. While `left < right`:
#    a. Compute `mid = left + (right - left) // 2`.
#    b. If `isBadVersion(mid)` is `True`:
#       - Set `right = mid`.
#    c. Else:
#       - Set `left = mid + 1`.
# 3. Return `left`.

# ==========================================
# Python Code
# ==========================================
# The isBadVersion API is already defined for you.
# def isBadVersion(version: int) -> bool:

class Solution:
    def firstBadVersion(self, n: int) -> int:
        left = 1
        right = n

        while left < right:
            # Find the middle version
            mid = left + (right - left) // 2

            if isBadVersion(mid):
                # mid is bad; the first bad version is at mid or to its left
                right = mid
            else:
                # mid is good; the first bad version must be to its right
                left = mid + 1

        return left

# ==========================================
# Dry Run
# ==========================================
# Input: n = 5, bad = 4 (versions: [1:G, 2:G, 3:G, 4:B, 5:B])
# left = 1, right = 5
#
# Iteration 1: left (1) < right (5)
# - mid = 1 + (5 - 1) // 2 = 3
# - isBadVersion(3) -> False (version 3 is good)
# - left = mid + 1 = 4
#
# Iteration 2: left (4) < right (5)
# - mid = 4 + (5 - 4) // 2 = 4
# - isBadVersion(4) -> True (version 4 is bad)
# - right = mid = 4
#
# Loop terminates because left == right == 4
# Output: 4

# ==========================================
# Interview Explanation
# ==========================================
# Since every version after a bad version is also bad, the versions exhibit
# a monotonic property (`False` followed by `True`). Instead of checking
# sequentially in O(n) API calls, I apply Binary Search over `[1, n]`. If `mid`
# is bad, I keep `mid` as a candidate by setting `right = mid`; otherwise, I
# discard `mid` and everything before it with `left = mid + 1`. When `left` and
# `right` meet, they pinpoint the first bad version in O(log n) calls.

# ==========================================
# Time Complexity
# ==========================================
# O(log n) where n is the total number of versions.
# The search space is halved on every iteration, minimizing API calls.

# ==========================================
# Space Complexity
# ==========================================
# O(1) auxiliary space, using only three integer variables (`left`, `right`, `mid`).

# ==========================================
# Trick to Remember
# ==========================================
# `mid = left + (right - left) // 2` ->
# If `isBadVersion(mid)` is True: `right = mid`; else: `left = mid + 1` -> Return `left`.