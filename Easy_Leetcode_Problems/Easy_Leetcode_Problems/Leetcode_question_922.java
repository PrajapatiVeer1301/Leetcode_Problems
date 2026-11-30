// ==========================================
// Logic
// ==========================================
// - Use two pointers: `even` starting at index 0 and `odd` starting at index 1.
// - Traverse the array while both pointers are within the array bounds.
// - If the element at the `even` index is already even, move `even` forward by 2.
// - If the element at the `odd` index is already odd, move `odd` forward by 2.
// - If both elements are misplaced (odd number at `even` index and even number
//   at `odd` index), swap them and move both pointers forward by 2.
// - Return the modified array.

// ==========================================
// Algorithm
// ==========================================
// 1. Initialize n = nums.length, even = 0, and odd = 1.
// 2. Loop while even < n and odd < n:
//    a. If nums[even] % 2 == 0, increment even by 2.
//    b. Else if nums[odd] % 2 == 1, increment odd by 2.
//    c. Else, swap nums[even] and nums[odd], then increment both even and odd by 2.
// 3. Return nums.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int n = nums.length;
        int even = 0; // Pointer for even indices (0, 2, 4, ...)
        int odd = 1;  // Pointer for odd indices (1, 3, 5, ...)

        while (even < n && odd < n) {
            if (nums[even] % 2 == 0) {
                // Even index already has an even number; move to next even index.
                even += 2;
            } else if (nums[odd] % 2 == 1) {
                // Odd index already has an odd number; move to next odd index.
                odd += 2;
            } else {
                // Both elements are at the wrong parity indices; swap them.
                int temp = nums[even];
                nums[even] = nums[odd];
                nums[odd] = temp;
                even += 2;
                odd += 2;
            }
        }

        return nums;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: nums = [4, 2, 5, 7]
// n = 4, even = 0, odd = 1
//
// Step 1:
// even = 0, odd = 1
// nums[0] = 4 (even) -> Condition nums[even] % 2 == 0 is True.
// Move even pointer: even = 0 + 2 = 2
// Array remains: [4, 2, 5, 7]
//
// Step 2:
// even = 2, odd = 1
// nums[2] = 5 (odd) -> Not even.
// nums[1] = 2 (even) -> Not odd.
// Both are misplaced -> Swap nums[2] and nums[1].
// Array becomes: [4, 5, 2, 7]
// Move both pointers: even = 2 + 2 = 4, odd = 1 + 2 = 3
//
// Step 3:
// Loop terminates because even < n (4 < 4) is False.
//
// Output: [4, 5, 2, 7]

// ==========================================
// Interview Explanation
// ==========================================
// I use a two-pointer approach to solve this in-place without extra memory.
// One pointer tracks even indices starting at 0, and the other tracks odd
// indices starting at 1. Whenever an even index holds a valid even number,
// I advance the even pointer by 2. Similarly, when an odd index holds an odd
// number, I advance the odd pointer by 2. When both pointers stop at misplaced
// values, I swap them directly so both indices become valid at once.

// ==========================================
// Time Complexity
// ==========================================
// O(n) in the worst case.
// Each pointer moves forward by 2 steps in every iteration, visiting each
// element at most once.

// ==========================================
// Space Complexity
// ==========================================
// O(1) auxiliary space.
// The array is modified in-place using only a few integer variables.

// ==========================================
// Trick to Remember
// ==========================================
// Two pointers jumping by +2:
// `even` checks 0, 2, 4...
// `odd` checks 1, 3, 5...
// Both stuck on wrong parity? Swap and jump +2!