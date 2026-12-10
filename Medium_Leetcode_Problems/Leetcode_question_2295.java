// ==========================================
// Logic
// ==========================================
// - Build a HashMap `pos` that maps each distinct number in `nums` to its
//   current index: `value -> index`.
// - Iterate through each `op` pair `[oldVal, newVal]` in `operations`:
//   - Look up the index `idx` of `oldVal` in `pos` in O(1) time.
//   - Replace `nums[idx]` with `newVal`.
//   - Remove `oldVal` from `pos` and insert `newVal` pointing to `idx`.
// - Return the updated `nums` array after all operations complete.

// ==========================================
// Algorithm
// ==========================================
// 1. Initialize `Map<Integer, Integer> pos = new HashMap<>()`.
// 2. Loop `int i = 0` to `nums.length - 1`:
//    a. Put `(nums[i], i)` into `pos`.
// 3. Loop through each `int[] op` in `operations`:
//    a. Set `int oldVal = op[0]` and `int newVal = op[1]`.
//    b. Get `int idx = pos.get(oldVal)`.
//    c. Update `nums[idx] = newVal`.
//    d. Remove `oldVal` from `pos` and put `(newVal, idx)`.
// 4. Return `nums`.

// ==========================================
// Java Code
// ==========================================
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Map each distinct element to its current index
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            pos.put(nums[i], i);
        }

        // Apply each replacement operation in O(1) time
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = pos.get(oldVal);
            nums[idx] = newVal;

            pos.remove(oldVal);
            pos.put(newVal, idx);
        }

        return nums;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: nums = [1, 2, 4, 6], operations = [[1, 3], [4, 7], [6, 1]]
//
// Step 1: Build index map `pos`
// pos = {1=0, 2=1, 4=2, 6=3}
//
// Step 2: Process operations
// - Operation [1, 3]:
//   idx = pos.get(1) = 0 -> nums[0] = 3 -> nums = [3, 2, 4, 6]
//   pos.remove(1), pos.put(3, 0) -> pos = {2=1, 4=2, 6=3, 3=0}
//
// - Operation [4, 7]:
//   idx = pos.get(4) = 2 -> nums[2] = 7 -> nums = [3, 2, 7, 6]
//   pos.remove(4), pos.put(7, 2) -> pos = {2=1, 6=3, 3=0, 7=2}
//
// - Operation [6, 1]:
//   idx = pos.get(6) = 3 -> nums[3] = 1 -> nums = [3, 2, 7, 1]
//   pos.remove(6), pos.put(1, 3) -> pos = {2=1, 3=0, 7=2, 1=3}
//
// Output: [3, 2, 7, 1]

// ==========================================
// Interview Explanation
// ==========================================
// Searching the array linearly for every replacement would take O(n * m) time.
// Since all elements in `nums` remain distinct after every operation, we can
// store each value's current index in a HashMap. For each operation, we look
// up the index of `oldVal` in O(1) average time, update `nums[idx]` in-place,
// and update the map to point `newVal` to that same index. This reduces the
// overall runtime to O(n + m).

// ==========================================
// Time Complexity
// ==========================================
// O(n + m) where n is the length of `nums` (building the initial HashMap)
// and m is the length of `operations` (each lookup and update takes O(1) average time).

// ==========================================
// Space Complexity
// ==========================================
// O(n) auxiliary space to store the `pos` HashMap of n distinct elements.

// ==========================================
// Trick to Remember
// ==========================================
// Distinct elements + fast value-to-index lookup = HashMap `value -> index`!
// Update `nums[idx]`, `pos.remove(oldVal)`, and `pos.put(newVal, idx)`.