# ==========================================
# Logic
# ==========================================
# - Initialize an `answer` list of size `n` (same length as `s`).
# - Perform a Two-Pass scan (Left-to-Right, then Right-to-Left) to find the
#   minimum distance to character `c` from both directions.
# - Pass 1 (Left-to-Right): Track the most recent index `prev` where `c` appeared
#   (initialized to `float('-inf')` so `i - prev` is infinitely large before the first `c`).
#   Set `answer[i] = i - prev`.
# - Pass 2 (Right-to-Left): Track the most recent index `prev` where `c` appeared
#   from the right (initialized to `float('inf')` so `prev - i` is infinitely large).
#   Update `answer[i] = min(answer[i], prev - i)`.
# - Return the `answer` list.

# ==========================================
# Algorithm
# ==========================================
# 1. Set `n = len(s)`, initialize `answer = [0] * n`.
# 2. Initialize `prev = float('-inf')`.
# 3. Loop `i` from `0` to `n - 1`:
#    a. If `s[i] == c`, set `prev = i`.
#    b. Set `answer[i] = i - prev`.
# 4. Reset `prev = float('inf')`.
# 5. Loop `i` from `n - 1` down to `0`:
#    a. If `s[i] == c`, set `prev = i`.
#    b. Set `answer[i] = min(answer[i], prev - i)`.
# 6. Return `answer`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def shortestToChar(self, s: str, c: str) -> list[int]:
        n = len(s)
        answer = [0] * n

        # 1. Left-to-Right pass: distance from the nearest 'c' on the left
        prev = float('-inf')
        for i in range(n):
            if s[i] == c:
                prev = i
            answer[i] = i - prev

        # 2. Right-to-Left pass: take the minimum with distance from nearest 'c' on the right
        prev = float('inf')
        for i in range(n - 1, -1, -1):
            if s[i] == c:
                prev = i
            answer[i] = min(answer[i], prev - i)

        return answer

# ==========================================
# Dry Run
# ==========================================
# Input: s = "aaab", c = "b"
# n = 4
#
# Pass 1: Left-to-Right (prev starts at -inf)
# - i = 0 ('a'): prev = -inf -> answer[0] = 0 - (-inf) = inf
# - i = 1 ('a'): prev = -inf -> answer[1] = 1 - (-inf) = inf
# - i = 2 ('a'): prev = -inf -> answer[2] = 2 - (-inf) = inf
# - i = 3 ('b'): prev = 3    -> answer[3] = 3 - 3 = 0
# answer after Pass 1 = [inf, inf, inf, 0]
#
# Pass 2: Right-to-Left (prev starts at inf)
# - i = 3 ('b'): prev = 3 -> answer[3] = min(0, 3 - 3) = 0
# - i = 2 ('a'): prev = 3 -> answer[2] = min(inf, 3 - 2) = 1
# - i = 1 ('a'): prev = 3 -> answer[1] = min(inf, 3 - 1) = 2
# - i = 0 ('a'): prev = 3 -> answer[0] = min(inf, 3 - 0) = 3
#
# Output: [3, 2, 1, 0]

# ==========================================
# Interview Explanation
# ==========================================
# For any index `i`, the closest occurrence of character `c` is either to its
# left or to its right. Instead of searching outward from every index (which
# would take O(n^2)), I use a two-pass linear approach. First, I scan left-to-right
# to record the distance from the nearest `c` on the left. Second, I scan
# right-to-left to compute the distance from the nearest `c` on the right and
# keep the minimum of the two distances.

# ==========================================
# Time Complexity
# ==========================================
# O(n) where n is the length of string `s`.
# The string is traversed exactly twice in linear time.

# ==========================================
# Space Complexity
# ==========================================
# O(1) auxiliary space (excluding the output `answer` list of size n).

# ==========================================
# Trick to Remember
# ==========================================
# Two-Pass Scan:
# Left -> Right (`i - prev`)
# Right -> Left (`min(answer[i], prev - i)`)