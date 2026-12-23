# ==========================================
# Logic
# ==========================================
# - An ugly number is a positive integer whose only prime factors are 2, 3, and 5.
# - If `n <= 0`, return `False` immediately (0 and negative numbers are never ugly).
# - Repeatedly divide `n` by 2, 3, and 5 as long as it is evenly divisible by them.
# - If the final value of `n` becomes `1`, it had no other prime factors -> return `True`.
# - Otherwise, return `False`.

# ==========================================
# Algorithm
# ==========================================
# 1. If `n <= 0`, return `False`.
# 2. Loop `factor` in `[2, 3, 5]`:
#    a. While `n % factor == 0`, set `n //= factor`.
# 3. Return `n == 1`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def isUgly(self, n: int) -> bool:
        # 0 and negative numbers are not ugly numbers
        if n <= 0:
            return False

        # Keep dividing n by 2, 3, and 5 while divisible
        for factor in (2, 3, 5):
            while n % factor == 0:
                n //= factor

        # If only 1 remains, all prime factors were 2, 3, or 5
        return n == 1

# ==========================================
# Dry Run
# ==========================================
# Example 1: n = 6
# - 6 > 0 -> proceed
# - factor = 2: 6 % 2 == 0 -> n = 3 (3 % 2 != 0)
# - factor = 3: 3 % 3 == 0 -> n = 1 (1 % 3 != 0)
# - factor = 5: 1 % 5 != 0
# - n == 1 -> returns True
#
# Example 3: n = 14
# - 14 > 0 -> proceed
# - factor = 2: 14 % 2 == 0 -> n = 7
# - factor = 3: 7 % 3 != 0
# - factor = 5: 7 % 5 != 0
# - n == 1 (7 == 1) -> returns False

# ==========================================
# Interview Explanation
# ==========================================
# To check if a number contains only 2, 3, and 5 as its prime factors,
# I first rule out non-positive numbers (`n <= 0`). Then I divide `n`
# repeatedly by 2, 3, and 5 until it is no longer divisible by any of them.
# If the remaining value is 1, the number is ugly; otherwise, another prime
# factor is left over, so I return False.

# ==========================================
# Time Complexity
# ==========================================
# O(log n) — We divide `n` by 2, 3, or 5 in each step.

# ==========================================
# Space Complexity
# ==========================================
# O(1) — No extra memory is used.

# ==========================================
# Trick to Remember
# ==========================================
# `if n <= 0: return False` -> divide out 2, 3, and 5 -> `return n == 1`