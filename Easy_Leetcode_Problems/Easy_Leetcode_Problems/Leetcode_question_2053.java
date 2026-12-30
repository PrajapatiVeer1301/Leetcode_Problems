// ==========================================
// Logic
// ==========================================
// - A string is "distinct" if it appears exactly once in `arr`.
// - First, count the frequency of every string using a `HashMap<String, Integer>`.
// - Second, iterate through `arr` again in its original order:
//   - If a string has a frequency of 1, decrement `k`.
//   - As soon as `k == 0`, return that string.
// - If the loop finishes without `k` reaching 0, return `""`.

// ==========================================
// Algorithm
// ==========================================
// 1. Create `Map<String, Integer> count = new HashMap<>()`.
// 2. For each `String s` in `arr`, increment its count:
//    `count.put(s, count.getOrDefault(s, 0) + 1)`.
// 3. For each `String s` in `arr`:
//    a. If `count.get(s) == 1`:
//       i. Decrement `k--`.
//       ii. If `k == 0`, return `s`.
// 4. Return `""`.

// ==========================================
// Java Code
// ==========================================
import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        // Step 1: Count the frequency of each string
        Map<String, Integer> count = new HashMap<>();
        for (String s : arr) {
            count.put(s, count.getOrDefault(s, 0) + 1);
        }

        // Step 2: Find the kth distinct string in original order
        for (String s : arr) {
            if (count.get(s) == 1) {
                k--;
                if (k == 0) {
                    return s;
                }
            }
        }

        // Fewer than k distinct strings exist
        return "";
    }
}

// ==========================================
// Dry Run
// ==========================================
// Example 1: arr = ["d", "b", "c", "b", "c", "a"], k = 2
// count = {"d": 1, "b": 2, "c": 2, "a": 1}
// - s = "d": count == 1 -> k becomes 1
// - s = "b": count == 2 -> skip
// - s = "c": count == 2 -> skip
// - s = "b": count == 2 -> skip
// - s = "c": count == 2 -> skip
// - s = "a": count == 1 -> k becomes 0 -> return "a"
//
// Output: "a"

// ==========================================
// Interview Explanation
// ==========================================
// To find the kth distinct string while preserving the original array order,
// I use a two-pass approach with a `HashMap`. In the first pass, I record the
// frequency of each string. In the second pass, I traverse `arr` again and
// decrement `k` every time I encounter a string with a count of `1`. The
// moment `k` hits `0`, I return that string; otherwise, I return `""`.

// ==========================================
// Time Complexity
// ==========================================
// O(n) — Two linear passes over `arr` (where n is the length of `arr`).

// ==========================================
// Space Complexity
// ==========================================
// O(n) — Auxiliary space for the `HashMap` storing string frequencies.

// ==========================================
// Trick to Remember
// ==========================================
// Count with HashMap -> loop `arr` in order -> if `count == 1`, `k--` -> `k == 0` return `s`!