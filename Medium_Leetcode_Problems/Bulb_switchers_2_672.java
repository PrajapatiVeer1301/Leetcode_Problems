// ==========================================
// Logic
// ==========================================
// - Because button operations commute (order does not matter) and pressing any
//   button twice cancels out, only the parity (odd/even count) of presses matters.
// - Notice that Button 1 (all) = Button 2 (even) + Button 3 (odd), and the
//   bulb pattern repeats every 6 bulbs. In fact, the distinct states are fully
//   determined by the first 3 bulbs (n = 1, 2, 3).
// - Case analysis:
//   - If `presses == 0`: Only 1 state (all bulbs ON).
//   - If `n == 1`: 2 states (`[ON]` or `[OFF]`).
//   - If `n == 2`: 3 states when `presses == 1`, 4 states when `presses >= 2`.
//   - If `n >= 3`:
//     - `presses == 1` -> 4 states
//     - `presses == 2` -> 7 states
//     - `presses >= 3` -> 8 states (maximum possible)

// ==========================================
// Algorithm
// ==========================================
// 1. If `presses == 0`, return `1`.
// 2. If `n == 1`, return `2`.
// 3. If `n == 2`, return `(presses == 1) ? 3 : 4`.
// 4. If `presses == 1`, return `4`.
// 5. If `presses == 2`, return `7`.
// 6. Return `8`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public int flipLights(int n, int presses) {
        // No button pressed -> only the initial state (all ON)
        if (presses == 0) {
            return 1;
        }

        // Only 1 bulb -> [ON] or [OFF]
        if (n == 1) {
            return 2;
        }

        // 2 bulbs -> 3 states for 1 press, 4 states for 2+ presses
        if (n == 2) {
            return presses == 1 ? 3 : 4;
        }

        // 3 or more bulbs (n >= 3)
        if (presses == 1) {
            return 4;
        }
        if (presses == 2) {
            return 7;
        }

        // For n >= 3 and presses >= 3, at most 8 distinct states are possible
        return 8;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Example 1: n = 1, presses = 1 -> hits `if (n == 1)` -> returns 2
// Example 2: n = 2, presses = 1 -> hits `if (n == 2)` -> returns 3
// Example 3: n = 3, presses = 1 -> hits `if (presses == 1)` -> returns 4
// Example 4: n = 3, presses = 2 -> hits `if (presses == 2)` -> returns 7
// Example 5: n = 10, presses = 5 -> returns 8

// ==========================================
// Interview Explanation
// ==========================================
// Since pressing any button twice cancels out and the order of presses doesn't
// matter, the entire problem depends only on the first 3 bulbs and the number
// of presses up to 3. Moreover, Button 1 has the same effect as pressing both
// Button 2 and Button 3. That limits the entire state space to at most 8
// distinct configurations, allowing us to solve the problem directly in O(1)
// time via simple case analysis.

// ==========================================
// Time Complexity
// ==========================================
// O(1) — Only constant-time conditional checks are performed.

// ==========================================
// Space Complexity
// ==========================================
// O(1) — No extra memory is used.

// ==========================================
// Trick to Remember
// ==========================================
// p=0 -> 1 | n=1 -> 2 | n=2 -> (p==1 ? 3 : 4) | n>=3 -> p=1: 4, p=2: 7, p>=3: 8