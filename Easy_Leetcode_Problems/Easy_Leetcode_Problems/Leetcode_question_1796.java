// ==========================================
// Logic
// ==========================================
// - We need to find the second largest distinct numerical digit in string `s`.
// - Track two variables: `first` (largest digit) and `second` (second largest digit),
//   both initialized to `-1`.
// - Iterate through each character `ch` in `s`:
//   - If `ch` is a digit, convert it to an integer `d = ch - '0'`.
//   - If `d > first`: shift `first` down to `second`, and update `first = d`.
//   - Else if `d < first && d > second`: update `second = d`.
// - Return `second` (it stays `-1` if fewer than two distinct digits exist).

// ==========================================
// Algorithm
// ==========================================
// 1. Initialize `int first = -1` and `int second = -1`.
// 2. For each character `ch` in `s.toCharArray()`:
//    a. If `Character.isDigit(ch)`:
//       i. `int d = ch - '0';`
//       ii. If `d > first`:
//           - `second = first;`
//           - `first = d;`
//       iii. Else if `d < first && d > second`:
//           - `second = d;`
// 3. Return `second`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public int secondHighest(String s) {
        int first = -1;
        int second = -1;

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int d = ch - '0';
                if (d > first) {
                    second = first;
                    first = d;
                } else if (d < first && d > second) {
                    second = d;
                }
            }
        }

        return second;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Example 1: s = "dfa12321afd"
// - 'd','f','a': skip
// - '1': d=1 > first(-1)  -> second = -1, first = 1
// - '2': d=2 > first(1)   -> second = 1,  first = 2
// - '3': d=3 > first(2)   -> second = 2,  first = 3
// - '2': 2 < 3 && 2 > 2 False -> skip
// - '1': 1 < 3 && 1 > 2 False -> skip
// - 'a','f','d': skip
// Output: 2
//
// Example 2: s = "abc1111"
// - '1': first = 1, second = -1
// - remaining '1's: not > first and not strictly < first -> skip
// Output: -1

// ==========================================
// Interview Explanation
// ==========================================
// Instead of collecting digits into a set and sorting them, I solve this in a
// single pass with O(1) extra space by tracking the top two distinct digits,
// `first` and `second`, initialized to `-1`. Whenever I see a digit larger
// than `first`, I demote `first` to `second` and update `first`. If the digit
// falls strictly between `second` and `first`, I update `second`. This naturally
// ignores duplicates and returns `-1` if no second largest digit exists.

// ==========================================
// Time Complexity
// ==========================================
// O(n) — Single linear pass over the string `s`.

// ==========================================
// Space Complexity
// ==========================================
// O(1) — Only two integer variables (`first` and `second`) are used.

// ==========================================
// Trick to Remember
// ==========================================
// `d > first` -> shift down | `d < first && d > second` -> update `second` | init both to `-1`!