# ==========================================
# Logic
# ==========================================
# - Addition without `+` or `-` uses two bitwise operations:
#   1. `a ^ b` (XOR): Gives the sum WITHOUT carry.
#   2. `(a & b) << 1` (AND + Left Shift): Gives the CARRY to add next.
# - Unlike Java, Python integers have arbitrary precision (no fixed 32-bit limit).
#   For negative numbers, a naive `while b != 0` loop runs infinitely because of
#   infinite leading 1s.
# - To solve this, apply a 32-bit bitmask (`mask = 0xFFFFFFFF`) after each step
#   to simulate 32-bit two's complement arithmetic.
# - Once `b == 0`, if `a` exceeds the max signed 32-bit integer (`0x7FFFFFFF`),
#   it represents a negative number—convert it back to Python's negative format
#   using `~(a ^ mask)`.

# ==========================================
# Algorithm
# ==========================================
# 1. Define `mask = 0xFFFFFFFF` and `max_int = 0x7FFFFFFF`.
# 2. Loop while `b != 0`:
#    a. Compute carry: `carry = ((a & b) << 1) & mask`
#    b. Compute sum without carry: `a = (a ^ b) & mask`
#    c. Set `b = carry`
# 3. Return `a if a <= max_int else ~(a ^ mask)`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def getSum(self, a: int, b: int) -> int:
        mask = 0xFFFFFFFF      # 32 bits of 1s
        max_int = 0x7FFFFFFF   # Maximum positive 32-bit signed int (2^31 - 1)

        while b != 0:
            # Find the carry bits, shift left by 1, and mask to 32 bits
            carry = ((a & b) << 1) & mask

            # Add without carrying using XOR and mask to 32 bits
            a = (a ^ b) & mask

            # Store carry in b to add in the next iteration
            b = carry

        # Convert back to Python negative integer if the sign bit (32nd bit) is set
        return a if a <= max_int else ~(a ^ mask)

# ==========================================
# Dry Run
# ==========================================
# Example: a = 2 (0010), b = 3 (0011)
#
# Iteration 1: b (3) != 0
# - carry = ((0010 & 0011) << 1) & mask = (0010 << 1) & mask = 0100 (4)
# - a     = (0010 ^ 0011) & mask = 0001 (1)
# - b     = 0100 (4)
#
# Iteration 2: b (4) != 0
# - carry = ((0001 & 0100) << 1) & mask = (0000 << 1) & mask = 0000 (0)
# - a     = (0001 ^ 0100) & mask = 0101 (5)
# - b     = 0000 (0)
#
# Loop ends because b == 0.
# 5 <= max_int -> return 5
#
# Output: 5

# ==========================================
# Interview Explanation
# ==========================================
# Since `+` and `-` are disallowed, I simulate binary addition with bitwise
# operations: XOR (`a ^ b`) computes the sum without carries, and `(a & b) << 1`
# computes the carry bits to be added in the next step. Because Python integers
# have arbitrary bit width, negative numbers would cause an infinite loop with
# a naive implementation. Applying a 32-bit mask (`0xFFFFFFFF`) restricts the
# calculation to standard 32-bit two's complement behavior, and `~(a ^ mask)`
# restores the negative sign if the result exceeds `0x7FFFFFFF`.

# ==========================================
# Time Complexity
# ==========================================
# O(1) — Because of the 32-bit mask, the loop runs at most 32 times.

# ==========================================
# Space Complexity
# ==========================================
# O(1) — Uses only a fixed number of integer variables.

# ==========================================
# Trick to Remember
# ==========================================
# Carry = `((a & b) << 1) & mask`
# Sum   = `(a ^ b) & mask`
# Return: `a if a <= 0x7FFFFFFF else ~(a ^ 0xFFFFFFFF)`