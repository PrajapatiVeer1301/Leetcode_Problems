// ## LOGIC:
// Store each string from list1 along with its index in a HashMap.
// Traverse every string in list2.
// Check whether the current string exists in the HashMap.
// If it exists, calculate the sum of both indexes.
// Keep the string with the minimum index sum.
// If multiple strings have the same minimum sum, keep all of them.

// ## ALGORITHM:
// 1. Create a HashMap to store strings and their indexes from list1.
// 2. Initialize minSum with Integer.MAX_VALUE.
// 3. Create an empty result list.
// 4. Traverse list2 using its index.
// 5. Check whether the current string exists in the HashMap.
// 6. Calculate the index sum.
// 7. If the sum is smaller than minSum:
//    Update minSum and clear the result list.
//    Add the current string to the result.
// 8. If the sum equals minSum:
//    Add the current string to the result.
// 9. Return the result.

// ## CODE:

import java.util.*;

class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {

        // Store strings and their indexes from list1.
        HashMap<String, Integer> indexMap = new HashMap<>();

        for (int i = 0; i < list1.length; i++) {
            indexMap.put(list1[i], i);
        }

        int minSum = Integer.MAX_VALUE;
        List<String> result = new ArrayList<>();

        // Traverse list2 and find common strings.
        for (int j = 0; j < list2.length; j++) {

            String word = list2[j];

            if (indexMap.containsKey(word)) {

                // Calculate the sum of both indexes.
                int total = indexMap.get(word) + j;

                // Found a smaller index sum.
                if (total < minSum) {
                    minSum = total;
                    result.clear();
                    result.add(word);
                }

                // Found another string with the same minimum sum.
                else if (total == minSum) {
                    result.add(word);
                }
            }
        }

        return result.toArray(new String[0]);
    }
}

// ## DRY RUN:
// Input:
// list1 = ["Shogun", "Tapioca Express", "Burger King", "KFC"]
// list2 = ["KFC", "Shogun", "Burger King"]
//
// Step 1: Store list1 indexes in HashMap.
// Shogun = 0
// Tapioca Express = 1
// Burger King = 2
// KFC = 3
//
// Step 2: Check strings from list2.
//
// KFC:
// Index sum = 3 + 0 = 3
// Minimum sum = 3
// Result = ["KFC"]
//
// Shogun:
// Index sum = 0 + 1 = 1
// Minimum sum = 1
// Result = ["Shogun"]
//
// Burger King:
// Index sum = 2 + 2 = 4
// Ignore because 4 > 1.
//
// Output: ["Shogun"]


// ## INTERVIEW EXPLANATION:
// I use a HashMap to store every string from list1
// along with its index.
// Then I traverse list2 and check whether each string
// exists in the HashMap.
// If it exists, I calculate the sum of both indexes.
// I update the minimum sum and store all strings
// having the same minimum index sum.
// Finally, I return the result as a String array.


// ## TIME COMPLEXITY:
// O(n + m), where n is the length of list1
// and m is the length of list2.
// HashMap lookup takes O(1) on average.

// ## SPACE COMPLEXITY:
// O(n) for storing list1 strings and their indexes
// in the HashMap.
// The result list requires additional space.

// ## TRICK TO REMEMBER:
// HashMap = Store string and index.
// Common string = Check in HashMap.
// Index sum = list1 index + list2 index.
// Minimum index sum = Keep the smallest sum.
// Same minimum sum = Add all matching strings.