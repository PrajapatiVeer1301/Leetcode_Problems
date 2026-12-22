// ==========================================
// Logic
// ==========================================
// - Count the frequency of each character in string `s` using a `HashMap`
//   or a fixed-size integer array `int[26]` (since `s` only contains lowercase
//   English letters).
// - Collect all non-zero frequencies into a list (or array).
// - If the number of distinct characters (`freqList.size()`) is already `<= k`,
//   no deletions are required, so return `0`.
// - Otherwise, we need to completely eliminate `toRemove = freqList.size() - k`
//   distinct characters.
// - Greedy strategy: To minimize total deletions, sort the frequencies in
//   ascending order and sum the smallest `toRemove` frequencies.

// ==========================================
// Algorithm
// ==========================================
// 1. Create `int[] count = new int[26]` and count each character's frequency in `s`.
// 2. Add all frequencies `> 0` into a `List<Integer> freqs`.
// 3. If `freqs.size() <= k`, return `0`.
// 4. Sort `freqs` in ascending order using `Collections.sort(freqs)`.
// 5. Calculate `int toRemove = freqs.size() - k`.
// 6. Sum the first `toRemove` elements of `freqs` into `deletions` and return it.

// ==========================================
// Java Code
// ==========================================
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public int minDeletion(String s, int k) {
        // Count frequency of each lowercase English letter
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }

        // Collect only the non-zero frequencies
        List<Integer> freqs = new ArrayList<>();
        for (int f : count) {
            if (f > 0) {
                freqs.add(f);
            }
        }

        // If distinct characters are already at most k, no deletions needed
        if (freqs.size() <= k) {
            return 0;
        }

        // Sort frequencies in ascending order (greedy: remove least frequent first)
        Collections.sort(freqs);

        int toRemove = freqs.size() - k;
        int deletions = 0;
        for (int i = 0; i < toRemove; i++) {
            deletions += freqs.get(i);
        }

        return deletions;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Example 3: s = "yyyzz", k = 1
//
// 1. count['y' - 'a'] = 3, count['z' - 'a'] = 2
// 2. freqs = [3, 2]
// 3. freqs.size() (2) > k (1) -> proceed
// 4. Collections.sort(freqs) -> freqs = [2, 3]
// 5. toRemove = 2 - 1 = 1
// 6. deletions = freqs.get(0) = 2
//
// Output: 2

// ==========================================
// Interview Explanation
// ==========================================
// To reduce the number of distinct characters to at most `k` with the fewest
// deletions, we should use a greedy approach: keep the `k` most frequent
// characters and completely delete the rest. I count character frequencies
// using a fixed 26-element array, extract the non-zero counts into a list,
// sort them in ascending order, and sum the smallest `distinctCount - k`
// frequencies.

// ==========================================
// Time Complexity
// ==========================================
// O(n + m log m) where n is the length of `s` and m is the number of distinct
// characters (at most 26, so sorting takes essentially O(1) time).

// ==========================================
// Space Complexity
// ==========================================
// O(1) auxiliary space, since the array and list hold at most 26 elements.

// ==========================================
// Trick to Remember
// ==========================================
// Count frequencies -> Keep non-zero -> Sort ascending ->
// Sum the first `(distinct - k)` smallest counts!