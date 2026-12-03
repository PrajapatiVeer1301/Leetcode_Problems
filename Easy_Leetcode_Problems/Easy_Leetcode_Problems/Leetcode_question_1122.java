// ==========================================
// Logic
// ==========================================
// - Count the frequency of every element in `arr1` using a HashMap (or a fixed
//   counting array of size 1001 since 0 <= arr1[i] <= 1000).
// - Iterate through `arr2` and place each element into `arr1` as many times
//   as its frequency count, then reset its count to 0.
// - Iterate through the remaining elements in ascending order (0 to 1000) and
//   place any element with count > 0 into `arr1`.
// - Return `arr1`.

// ==========================================
// Algorithm
// ==========================================
// 1. Initialize an integer array `count = new int[1001]` and `index = 0`.
// 2. Loop through `arr1` and increment `count[num]` for each element.
// 3. Loop through `arr2`:
//    a. While `count[num] > 0`, set `arr1[index++] = num` and decrement `count[num]`.
// 4. Loop `i` from `0` to `1000`:
//    a. While `count[i] > 0`, set `arr1[index++] = i` and decrement `count[i]`.
// 5. Return `arr1`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        // Constraints state 0 <= arr1[i], arr2[i] <= 1000
        int[] count = new int[1001];

        // Count frequency of each element in arr1
        for (int num : arr1) {
            count[num]++;
        }

        int index = 0;

        // 1. Place elements from arr2 in their exact relative order
        for (int num : arr2) {
            while (count[num] > 0) {
                arr1[index++] = num;
                count[num]--;
            }
        }

        // 2. Place remaining elements (not in arr2) in ascending order
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                arr1[index++] = i;
                count[i]--;
            }
        }

        return arr1;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: arr1 = [2, 3, 1, 3, 2, 4, 6, 7, 9, 2, 19], arr2 = [2, 1, 4, 3, 9, 6]
//
// Step 1: Populate `count` array
// count[1]=1, count[2]=3, count[3]=2, count[4]=1, count[6]=1, count[7]=1, count[9]=1, count[19]=1
// index = 0
//
// Step 2: Iterate through `arr2`
// - num = 2  -> places 2, 2, 2 (index = 3, count[2] = 0)
// - num = 1  -> places 1       (index = 4, count[1] = 0)
// - num = 4  -> places 4       (index = 5, count[4] = 0)
// - num = 3  -> places 3, 3    (index = 7, count[3] = 0)
// - num = 9  -> places 9       (index = 8, count[9] = 0)
// - num = 6  -> places 6       (index = 9, count[6] = 0)
//
// Step 3: Sweep `count` from 0 to 1000 for remaining elements
// - i = 7  (count[7] == 1)  -> places 7  (index = 10, count[7] = 0)
// - i = 19 (count[19] == 1) -> places 19 (index = 11, count[19] = 0)
//
// Output: [2, 2, 2, 1, 4, 3, 3, 9, 6, 7, 19]

// ==========================================
// Interview Explanation
// ==========================================
// Because the constraints guarantee values are between 0 and 1000, I use
// Counting Sort with a fixed-size frequency array of length 1001. I first
// tally all numbers in `arr1`. Next, I overwrite `arr1` following the order
// specified in `arr2`, decrementing each count to zero. Finally, a single
// linear pass from 0 to 1000 automatically places all remaining numbers in
// ascending order without needing a comparison sort.

// ==========================================
// Time Complexity
// ==========================================
// O(n + m + K) where n = arr1.length, m = arr2.length, and K = 1001 (the
// fixed value range). Since K is constant, this runs in O(n + m) linear time.

// ==========================================
// Space Complexity
// ==========================================
// O(K) = O(1001) = O(1) constant auxiliary space, as the frequency array size
// does not grow with input size and `arr1` is updated in-place.

// ==========================================
// Trick to Remember
// ==========================================
// Small range (0..1000) -> Use Counting Sort (`int[1001]`).
// Drain `arr2` first -> Linear scan `0..1000` for sorted leftovers!