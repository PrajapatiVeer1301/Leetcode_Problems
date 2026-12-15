# ==========================================
# Logic
# ==========================================
# - Split the input string `s` by whitespace (`s.split()`) into a list of words `words`.
# - Check if `len(pattern) != len(words)`; if they differ, a one-to-one bijection
#   is impossible, so return `False`.
# - Maintain two dictionaries to enforce a strict bidirectional mapping:
#   1. `char_to_word`: maps each character in `pattern` to its corresponding word.
#   2. `word_to_char`: maps each word in `words` to its corresponding character.
# - Iterate through `(char, word)` pairs using `zip(pattern, words)`:
#   - If `char` is already in `char_to_word` and its mapped word does not equal `word`,
#     return `False`.
#   - If `word` is already in `word_to_char` and its mapped character does not equal `char`,
#     return `False`.
#   - Otherwise, record both mappings: `char_to_word[char] = word` and `word_to_char[word] = char`.
# - If the loop finishes without any conflicts, return `True`.

# ==========================================
# Algorithm
# ==========================================
# 1. Split `s` into `words = s.split()`.
# 2. If `len(pattern) != len(words)`, return `False`.
# 3. Initialize `char_to_word = {}` and `word_to_char = {}`.
# 4. Loop through each `char, word` in `zip(pattern, words)`:
#    a. If `char in char_to_word and char_to_word[char] != word`, return `False`.
#    b. If `word in word_to_char and word_to_char[word] != char`, return `False`.
#    c. Set `char_to_word[char] = word` and `word_to_char[word] = char`.
# 5. Return `True`.

# ==========================================
# Python Code
# ==========================================
class Solution:
    def wordPattern(self, pattern: str, s: str) -> bool:
        words = s.split()

        # Lengths must match for a valid one-to-one bijection
        if len(pattern) != len(words):
            return False

        char_to_word = {}
        word_to_char = {}

        for char, word in zip(pattern, words):
            # Verify existing character -> word mapping
            if char in char_to_word and char_to_word[char] != word:
                return False

            # Verify existing word -> character mapping
            if word in word_to_char and word_to_char[word] != char:
                return False

            char_to_word[char] = word
            word_to_char[word] = char

        return True

# ==========================================
# Dry Run
# ==========================================
# Example 1: pattern = "abba", s = "dog cat cat dog"
# words = ["dog", "cat", "cat", "dog"]
# len(pattern) (4) == len(words) (4) -> proceed
#
# - Pair 1: char = 'a', word = "dog"
#   Neither exists -> char_to_word = {'a': "dog"}, word_to_char = {"dog": 'a'}
# - Pair 2: char = 'b', word = "cat"
#   Neither exists -> char_to_word = {'a': "dog", 'b': "cat"}, word_to_char = {"dog": 'a', "cat": 'b'}
# - Pair 3: char = 'b', word = "cat"
#   char_to_word['b'] == "cat" (True), word_to_char["cat"] == 'b' (True)
# - Pair 4: char = 'a', word = "dog"
#   char_to_word['a'] == "dog" (True), word_to_char["dog"] == 'a' (True)
#
# Output: True
#
# Example 2: pattern = "abba", s = "dog cat cat fish"
# - Pairs 1..3: maps 'a' <-> "dog", 'b' <-> "cat"
# - Pair 4: char = 'a', word = "fish"
#   'a' is in char_to_word, but "dog" != "fish" -> return False!

# ==========================================
# Interview Explanation
# ==========================================
# A valid match requires a strict bijection (one-to-one and onto mapping)
# between pattern characters and words. Using a single dictionary from character
# to word is insufficient because two different characters could map to the same
# word (e.g., pattern = "ab", s = "dog dog"). Therefore, I split `s` into words,
# verify equal lengths, and maintain two dictionaries (`char_to_word` and
# `word_to_char`) to verify consistency in both directions in O(1) average time
# per pair.

# ==========================================
# Time Complexity
# ==========================================
# O(n + m) where n is the length of `pattern` and m is the length of string `s`.
# Splitting `s` takes O(m) time, and checking each character-word pair takes O(n)
# average time (accounting for string hashing proportional to total word length m).

# ==========================================
# Space Complexity
# ==========================================
# O(n + m) auxiliary space to store the `words` list and both dictionaries.

# ==========================================
# Trick to Remember
# ==========================================
# Bijection = Two-way check! Use TWO dictionaries (`char_to_word` AND `word_to_char`)
# after checking `len(pattern) == len(words)`.