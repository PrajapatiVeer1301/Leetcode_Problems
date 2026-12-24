# ==========================================
# Logic
# ==========================================
# - A bulb ends up ON if and only if it is toggled an odd number of times.
# - Bulb `k` is toggled once for every divisor `d` of `k`.
# - Most integers have an even number of divisors because divisors come in pairs
#   `(d, k // d)`.
# - Only perfect squares (1, 4, 9, 16, ...) have an odd number of divisors,
#   because the square root pairs with itself.
# - Therefore, the number of bulbs that remain ON after `n` rounds equals the
#   count of perfect squares between 1 and `n`, which is simply `math.isqrt(n)`.

# ==========================================
# Algorithm
# ==========================================
# 1. Import `math`.
# 2. Return `math.isqrt(n)`.

# ==========================================
# Python Code
# ==========================================
import math

class Solution:
    def bulbSwitch(self, n: int) -> int:
        # Count of perfect squares from 1 to n is floor(sqrt(n))
        return math.isqrt(n)

# ==========================================
# Dry Run
# ==========================================
# Example 1: n = 3
# - math.isqrt(3) = 1
# - Output: 1
#
# Example 2: n = 0
# - math.isqrt(0) = 0
# - Output: 0
#
# Example 3: n = 9
# - math.isqrt(9) = 3 (bulbs 1, 4, and 9 are ON)
# - Output: 3

# ==========================================
# Interview Explanation
# ==========================================
# Instead of simulating `n` rounds (which would take O(n^2) time and fail for
# n up to 10^9), we observe that bulb `k` is toggled once for each of its
# divisors. Divisors normally come in pairs, giving an even toggle count so
# the bulb ends up OFF. Only perfect squares have an odd number of divisors
# (since one divisor is repeated). Thus, the answer is simply the number of
# perfect squares <= n, which is `math.isqrt(n)`. Using `math.isqrt()` also
# avoids floating-point precision issues for very large integers.

# ==========================================
# Time Complexity
# ==========================================
# O(1) — Computing the integer square root takes constant time.

# ==========================================
# Space Complexity
# ==========================================
# O(1) — No extra memory is used.

# ==========================================
# Trick to Remember
# ==========================================
# Only perfect squares stay ON -> `return math.isqrt(n)`