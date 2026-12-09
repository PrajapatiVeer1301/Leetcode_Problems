// ==========================================
// Logic
// ==========================================
// - Compute the bitwise XOR of all elements in `nums` (`xorAll`). Because `x ^ x = 0`
//   and `x ^ 0 = x`, all duplicate numbers cancel out, leaving `xorAll = a ^ b`
//   (the XOR of the two unique numbers).
// - Find the rightmost set bit (`1`) in `xorAll` using `diffBit = xorAll & -xorAll`.
//   Since `a` and `b` are distinct, they differ at this bit position (one has `1`,
//   the other has `0`).
// - Partition all numbers in `nums` into two groups based on whether `diffBit` is
//   set (`(num & diffBit) != 0`) or not, and XOR the numbers within each group.
// - Duplicate numbers fall into the same group and cancel out, isolating `num1`
//   and `num2` in their respective groups.
// - Return `new int[]{num1, num2}`.

// ==========================================
// Algorithm
// ==========================================
// 1. Initialize `int xorAll = 0`.
// 2. Loop through each `num` in `nums`:
//    a. Set `xorAll ^= num`.
// 3. Isolate the rightmost set bit: `int diffBit = xorAll & -xorAll`.
// 4. Initialize `int num1 = 0` and `int num2 = 0`.
// 5. Loop through each `num` in `nums`:
//    a. If `(num & diffBit) != 0`, set `num1 ^= num`.
//    b. Else, set `num2 ^= num`.
// 6. Return `new int[]{num1, num2}`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public int[] singleNumber(int[] nums) {
        // 1. XOR all elements -> duplicates cancel out, leaving a ^ b
        int xorAll = 0;
        for (int num : nums) {
            xorAll ^= num;
        }

        // 2. Find the rightmost set bit where the two unique numbers differ
        int diffBit = xorAll & -xorAll;

        // 3. Partition numbers into two groups using diffBit and XOR each group
        int num1 = 0;
        int num2 = 0;
        for (int num : nums) {
            if ((num & diffBit) != 0) {
                num1 ^= num;
            } else {
                num2 ^= num;
            }
        }

        return new int[]{num1, num2};
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: nums = [1, 2, 1, 3, 2, 5]
//
// Step 1: XOR all numbers
// xorAll = 1 ^ 2 ^ 1 ^ 3 ^ 2 ^ 5
//        = (1 ^ 1) ^ (2 ^ 2) ^ (3 ^ 5)
//        = 0 ^ 0 ^ (011 ^ 101)
//        = 110 (binary) = 6
//
// Step 2: Find rightmost set bit
// xorAll  =  6 -> 0110
// -xorAll = -6 -> 1010 (two's complement)
// diffBit = 6 & -6 = 0010 (binary) = 2
//
// Step 3: Partition into two groups based on bit 2 (`(num & 2) != 0`)
// - Group 1 (bit 2 is 1): [2, 3, 2]
//   num1 = 2 ^ 3 ^ 2 = 3
// - Group 2 (bit 2 is 0): [1, 1, 5]
//   num2 = 1 ^ 1 ^ 5 = 5
//
// Output: [3, 5]

// ==========================================
// Interview Explanation
// ==========================================
// XORing all elements eliminates every number that appears twice, leaving
// `xorAll = a ^ b`, the XOR of the two unique numbers. Since `a` and `b` are
// different, `xorAll` has at least one set bit. By isolating the rightmost set
// bit via `xorAll & -xorAll`, we get a mask that distinguishes `a` from `b`.
// Splitting the array into two buckets based on whether that bit is set ensures
// `a` and `b` land in separate buckets while every duplicate pair lands in the
// same bucket and cancels out, yielding both unique numbers in O(n) time and
// O(1) space.

// ==========================================
// Time Complexity
// ==========================================
// O(n) where n is the length of `nums`.
// The array is traversed twice in linear time.

// ==========================================
// Space Complexity
// ==========================================
// O(1) auxiliary space, using only a fixed number of integer variables.

// ==========================================
// Trick to Remember
// ==========================================
// XOR all (`a ^ b`) -> Isolate rightmost differing bit (`xorAll & -xorAll`) ->
// Split into two XOR buckets!