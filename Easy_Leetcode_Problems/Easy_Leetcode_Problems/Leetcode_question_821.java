// ==========================================
// Logic
// ==========================================
// - Initialize an `answer` array of size `n` (same length as `s`).
// - Perform a Two-Pass scan (Left-to-Right, then Right-to-Left) to find the
//   minimum distance to character `c` from both directions.
// - Pass 1 (Left-to-Right): Track the most recent index `prev` where `c` appeared
//   (initialized to `-n` so `i - prev` is safely large before the first `c`).
//   Set `answer[i] = i - prev`.
// - Pass 2 (Right-to-Left): Track the most recent index `prev` where `c` appeared
//   from the right (initialized to `2 * n` so `prev - i` is safely large).
//   Update `answer[i] = Math.min(answer[i], prev - i)`.
// - Return the `answer` array.

// ==========================================
// Algorithm
// ==========================================
// 1. Set `int n = s.length()`, initialize `int[] answer = new int[n]`.
// 2. Initialize `int prev = -n`.
// 3. Loop `int i = 0` to `n - 1`:
//    a. If `s.charAt(i) == c`, set `prev = i`.
//    b. Set `answer[i] = i - prev`.
// 4. Reset `prev = 2 * n`.
// 5. Loop `int i = n - 1` down to `0`:
//    a. If `s.charAt(i) == c`, set `prev = i`.
//    b. Set `answer[i] = Math.min(answer[i], prev - i)`.
// 6. Return `answer`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] answer = new int[n];

        // 1. Left-to-Right pass: distance from the nearest 'c' on the left
        int prev = -n; // Safe sentinel value to avoid integer overflow
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == c) {
                prev = i;
            }
            answer[i] = i - prev;
        }

        // 2. Right-to-Left pass: take the minimum with distance from nearest 'c' on the right
        prev = 2 * n; // Safe sentinel value to avoid integer overflow
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == c) {
                prev = i;
            }
            answer[i] = Math.min(answer[i], prev - i);
        }

        return answer;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: s = "aaab", c = 'b'
// n = 4
//
// Pass 1: Left-to-Right (prev starts at -4)
// - i = 0 ('a'): prev = -4 -> answer[0] = 0 - (-4) = 4
// - i = 1 ('a'): prev = -4 -> answer[1] = 1 - (-4) = 5
// - i = 2 ('a'): prev = -4 -> answer[2] = 2 - (-4) = 6
// - i = 3 ('b'): prev = 3  -> answer[3] = 3 - 3 = 0
// answer after Pass 1 = [4, 5, 6, 0]
//
// Pass 2: Right-to-Left (prev starts at 8)
// - i = 3 ('b'): prev = 3 -> answer[3] = min(0, 3 - 3) = 0
// - i = 2 ('a'): prev = 3 -> answer[2] = min(6, 3 - 2) = 1
// - i = 1 ('a'): prev = 3 -> answer[1] = min(5, 3 - 1) = 2
// - i = 0 ('a'): prev = 3 -> answer[0] = min(4, 3 - 0) = 3
//
// Output: [3, 2, 1, 0]

// ==========================================
// Interview Explanation
// ==========================================
// For any index `i`, the closest occurrence of character `c` is either to its
// left or to its right. Instead of searching outward from every index (which
// would take O(n^2)), I use a two-pass linear approach. First, I scan left-to-right
// to record the distance from the nearest `c` on the left. Second, I scan
// right-to-left to compute the distance from the nearest `c` on the right and
// keep the minimum of the two distances.

// ==========================================
// Time Complexity
// ==========================================
// O(n) where n is the length of string `s`.
// The string is traversed exactly twice in linear time.

// ==========================================
// Space Complexity
// ==========================================
// O(1) auxiliary space (excluding the output `answer` array of size n).

// ==========================================
// Trick to Remember
// ==========================================
// Two-Pass Scan:
// Left -> Right (`i - prev`)
// Right -> Left (`min(ans[i], prev - i)`)