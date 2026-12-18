// ==========================================
// Logic
// ==========================================
// - Java `int` is natively a fixed 32-bit signed integer (two's complement),
//   so we do NOT need a bitmask like in Python!
// - Addition without `+` or `-` uses two bitwise operations:
//   1. `a ^ b` (XOR): Gives the sum WITHOUT carry.
//   2. `(a & b) << 1` (AND + Left Shift): Gives the CARRY to add next.
// - Repeat until the carry (`b`) becomes 0.

// ==========================================
// Algorithm
// ==========================================
// 1. Loop while `b != 0`:
//    a. Compute carry: `int carry = (a & b) << 1;`
//    b. Compute sum without carry: `a = a ^ b;`
//    c. Set `b = carry;`
// 2. Return `a`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public int getSum(int a, int b) {
        while (b != 0) {
            // Find the carry bits and shift them left by 1
            int carry = (a & b) << 1;

            // Add without carrying using XOR
            a = a ^ b;

            // Store carry in b to add in the next iteration
            b = carry;
        }
        return a;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Example: a = 2 (0010), b = 3 (0011)
//
// Iteration 1: b (3) != 0
// - carry = (0010 & 0011) << 1 = (0010) << 1 = 0100 (4)
// - a     = 0010 ^ 0011 = 0001 (1)
// - b     = 0100 (4)
//
// Iteration 2: b (4) != 0
// - carry = (0001 & 0100) << 1 = (0000) << 1 = 0000 (0)
// - a     = 0001 ^ 0100 = 0101 (5)
// - b     = 0000 (0)
//
// Loop ends because b == 0.
// Output: 5

// ==========================================
// Interview Explanation
// ==========================================
// Since we cannot use `+` or `-`, I simulate binary addition using bit
// manipulation. XOR (`a ^ b`) adds the bits without handling carries, while
// AND shifted left (`(a & b) << 1`) computes the carry bits. I repeat this
// process until the carry (`b`) becomes 0. Because Java `int` is already a
// fixed 32-bit two's complement integer, this handles negative numbers
// automatically without needing a manual bitmask.

// ==========================================
// Time Complexity
// ==========================================
// O(1) — Java `int` is 32 bits, so the loop runs at most 32 times.

// ==========================================
// Space Complexity
// ==========================================
// O(1) — Uses only a single extra integer variable `carry`.

// ==========================================
// Trick to Remember
// ==========================================
// Carry = `(a & b) << 1`
// Sum   = `a ^ b`
// Loop while `b != 0`!