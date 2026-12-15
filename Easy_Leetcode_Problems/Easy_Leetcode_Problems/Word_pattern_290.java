// ==========================================
// Logic
// ==========================================
// - Split the input string `s` by single spaces (`s.split(" ")`) into an array
//   of words `words`.
// - Check if `pattern.length() != words.length`; if they differ, a one-to-one
//   bijection is impossible, so return `false`.
// - Maintain two HashMaps to enforce a strict bidirectional mapping:
//   1. `charToWord`: maps each character in `pattern` to its corresponding word.
//   2. `wordToChar`: maps each word in `words` to its corresponding character.
// - Iterate through index `i` from `0` to `pattern.length() - 1`:
//   - Extract `char c = pattern.charAt(i)` and `String w = words[i]`.
//   - If `c` is already in `charToWord` and its mapped word does not equal `w`,
//     return `false`.
//   - If `w` is already in `wordToChar` and its mapped character does not equal `c`,
//     return `false`.
//   - Otherwise, record both mappings: `charToWord.put(c, w)` and `wordToChar.put(w, c)`.
// - If the loop finishes without any conflicts, return `true`.

// ==========================================
// Algorithm
// ==========================================
// 1. Split `s` into `String[] words = s.split(" ")`.
// 2. If `pattern.length() != words.length`, return `false`.
// 3. Initialize `Map<Character, String> charToWord = new HashMap<>()` and
//    `Map<String, Character> wordToChar = new HashMap<>()`.
// 4. Loop `int i = 0` to `pattern.length() - 1`:
//    a. Set `char c = pattern.charAt(i)` and `String w = words[i]`.
//    b. If `charToWord.containsKey(c) && !charToWord.get(c).equals(w)`, return `false`.
//    c. If `wordToChar.containsKey(w) && wordToChar.get(w) != c`, return `false`.
//    d. Put `(c, w)` into `charToWord` and `(w, c)` into `wordToChar`.
// 5. Return `true`.

// ==========================================
// Java Code
// ==========================================
import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");

        // Lengths must match for a valid one-to-one bijection
        if (pattern.length() != words.length) {
            return false;
        }

        Map<Character, String> charToWord = new HashMap<>();
        Map<String, Character> wordToChar = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String w = words[i];

            // Verify existing character -> word mapping
            if (charToWord.containsKey(c) && !charToWord.get(c).equals(w)) {
                return false;
            }

            // Verify existing word -> character mapping
            if (wordToChar.containsKey(w) && wordToChar.get(w) != c) {
                return false;
            }

            charToWord.put(c, w);
            wordToChar.put(w, c);
        }

        return true;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Example 1: pattern = "abba", s = "dog cat cat dog"
// words = ["dog", "cat", "cat", "dog"]
// pattern.length() (4) == words.length (4) -> proceed
//
// - i = 0: c = 'a', w = "dog"
//   Neither exists -> charToWord = {'a': "dog"}, wordToChar = {"dog": 'a'}
// - i = 1: c = 'b', w = "cat"
//   Neither exists -> charToWord = {'a': "dog", 'b': "cat"}, wordToChar = {"dog": 'a', "cat": 'b'}
// - i = 2: c = 'b', w = "cat"
//   charToWord.get('b').equals("cat") (true), wordToChar.get("cat") == 'b' (true)
// - i = 3: c = 'a', w = "dog"
//   charToWord.get('a').equals("dog") (true), wordToChar.get("dog") == 'a' (true)
//
// Output: true
//
// Example 2: pattern = "abba", s = "dog cat cat fish"
// - i = 0..2: maps 'a' <-> "dog", 'b' <-> "cat"
// - i = 3: c = 'a', w = "fish"
//   charToWord.containsKey('a') is true, but "dog".equals("fish") is false -> return false!

// ==========================================
// Interview Explanation
// ==========================================
// A valid match requires a strict bijection (one-to-one and onto mapping)
// between pattern characters and words. Using a single map from character to
// word is insufficient because two different characters could map to the same
// word (e.g., pattern = "ab", s = "dog dog"). Therefore, I split `s` into
// words, verify equal lengths, and maintain two HashMaps (`charToWord` and
// `wordToChar`) to verify consistency in both directions in O(1) average time per
// pair.

// ==========================================
// Time Complexity
// ==========================================
// O(n + m) where n is the length of `pattern` and m is the length of string `s`.
// Splitting `s` takes O(m) time, and checking each character-word pair takes O(n)
// average time (accounting for string hashing proportional to total word length m).

// ==========================================
// Space Complexity
// ==========================================
// O(n + m) auxiliary space to store the `words` array and both HashMaps.

// ==========================================
// Trick to Remember
// ==========================================
// Bijection = Two-way check! Use TWO HashMaps (`charToWord` AND `wordToChar`)
// after checking `pattern.length() == words.length`.