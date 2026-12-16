# ==========================================
# Logic
# ==========================================
# - First check if `s` and `t` have the same length; if `len(s) != len(t)`,
#   they cannot be anagrams, so return `False`.
# - Use a hash map (dictionary) `count` to track the net frequency of each character:
#   - Loop through `(char_s, char_t)` pairs in `zip(s, t)`.
#   - Increment `count[char_s]` by 1 and decrement `count[char_t]` by 1.
# - Iterate over all values in `count.values()`: if any value is non-zero,
#   the character frequencies do not match, so return `False`.
# - If all counts balance out to zero, return `True`.
# - (Follow-up for Unicode: Because Python strings are sequences of Unicode code
#   points and dictionaries hash any Unicode character natively, this exact
#   solution works without modification for Unicode inputs).

# ==========================================
# Algorithm
# ==========================================
# 1. If `len(s) != len(t)`, return `False`.
# 2. Initialize `count = {}`.
# 3. Loop through each `char_s, char_t` in `zip(s, t)`:
#    a. Set `count[char_s] = count.get(char_s, 0) + 1`.
#    b. Set `count[char_t] = count.get(char_t, 0) - 1`.
# 4. Loop through each `val` in `count.values()`:
#    a. If `val != 0`, return `False`.
# 5. Return `True`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        # Lengths must match for t to be an anagram of s
        if len(s) != len(t):
            return False

        # Frequency map to track net character counts (works for Unicode too)
        count = {}

        # Increment for characters in s, decrement for characters in t
        for char_s, char_t in zip(s, t):
            count[char_s] = count.get(char_s, 0) + 1
            count[char_t] = count.get(char_t, 0) - 1

        # Verify all character counts balance out to zero
        for val in count.values():
            if val != 0:
                return False

        return True

# ==========================================
# Dry Run
# ==========================================
# Example 1: s = "anagram", t = "nagaram"
# len(s) (7) == len(t) (7) -> proceed
#
# Loop through pairs in zip(s, t):
# - Pair 1: 'a' (+1), 'n' (-1) -> count = {'a': 1, 'n': -1}
# - Pair 2: 'n' (+1), 'a' (-1) -> count = {'a': 0, 'n': 0}
# - Pair 3: 'a' (+1), 'g' (-1) -> count = {'a': 1, 'n': 0, 'g': -1}
# - Pair 4: 'g' (+1), 'a' (-1) -> count = {'a': 0, 'n': 0, 'g': 0}
# - Pair 5: 'r' (+1), 'r' (-1) -> count = {'a': 0, 'n': 0, 'g': 0, 'r': 0}
# - Pair 6: 'a' (+1), 'a' (-1) -> count = {'a': 0, 'n': 0, 'g': 0, 'r': 0}
# - Pair 7: 'm' (+1), 'm' (-1) -> count = {'a': 0, 'n': 0, 'g': 0, 'r': 0, 'm': 0}
#
# Check `count.values()`: all entries are 0 -> return True!
#
# Example 2: s = "rat", t = "car"
# - After loop: count = {'r': 0, 'a': 0, 't': 1, 'c': -1}
# - Check `count.values()`: 1 != 0 -> return False!

# ==========================================
# Interview Explanation
# ==========================================
# Two strings are anagrams if and only if they contain the exact same multiset
# of characters. Instead of sorting both strings in O(n log n) time, I verify
# equal lengths first and use a single dictionary to track net character counts
# in one pass—incrementing for `s` and decrementing for `t`. If every count
# balances to zero, `t` is a valid anagram of `s`. For the Unicode follow-up,
# Python 3 strings natively represent Unicode code points and Python dictionaries
# support arbitrary Unicode keys, so this implementation handles Unicode inputs
# directly without changes.

# ==========================================
# Time Complexity
# ==========================================
# O(n) where n is the length of string `s` (and `t`).
# Iterating through `zip(s, t)` and checking `count.values()` each take O(n) time.

# ==========================================
# Space Complexity
# ==========================================
# O(1) auxiliary space for lowercase English letters (at most 26 keys),
# or O(k) for k distinct Unicode characters in the general follow-up case.

# ==========================================
# Trick to Remember
# ==========================================
# `len(s) == len(t)` -> One dictionary `count = {}` ->
# `+1` for `s`, `-1` for `t` in `zip(s, t)` -> All values `0`! (Or `Counter(s) == Counter(t)`).