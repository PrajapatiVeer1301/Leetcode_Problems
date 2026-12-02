// ==========================================
// Logic
// ==========================================
// - Create a StringBuilder to efficiently construct the new string.
// - Iterate through each character of the input `address` string.
// - If the character is a period '.', append "[.]" to the StringBuilder.
// - Otherwise, append the character as it is.
// - Convert the StringBuilder to a String and return it.
// (Alternatively, use Java's built-in `address.replace(".", "[.]")`).

// ==========================================
// Algorithm
// ==========================================
// 1. Initialize an empty StringBuilder `sb`.
// 2. Loop through each character `c` in `address.toCharArray()`:
//    a. If `c == '.'`, append `"[.]"` to `sb`.
//    b. Else, append `c` to `sb`.
// 3. Return `sb.toString()`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public String defangIPaddr(String address) {
        StringBuilder sb = new StringBuilder();

        for (char c : address.toCharArray()) {
            if (c == '.') {
                // Replace period with "[.]"
                sb.append("[.]");
            } else {
                // Keep digits unchanged
                sb.append(c);
            }
        }

        return sb.toString();
    }
}

// ==========================================
// Dry Run
// ==========================================
// Input: address = "1.1.1.1"
// sb = ""
//
// Step 1: c = '1' -> Not '.' -> sb = "1"
// Step 2: c = '.' -> Is '.'  -> sb = "1[.]"
// Step 3: c = '1' -> Not '.' -> sb = "1[.]1"
// Step 4: c = '.' -> Is '.'  -> sb = "1[.]1[.]"
// Step 5: c = '1' -> Not '.' -> sb = "1[.]1[.]1"
// Step 6: c = '.' -> Is '.'  -> sb = "1[.]1[.]1[.]"
// Step 7: c = '1' -> Not '.' -> sb = "1[.]1[.]1[.]1"
//
// Output: "1[.]1[.]1[.]1"

// ==========================================
// Interview Explanation
// ==========================================
// Since Strings in Java are immutable, concatenating inside a loop would
// create multiple intermediate String objects. Instead, I use a StringBuilder
// to build the result in linear time. I iterate over every character in the
// IP address, appending "[.]" whenever I encounter a dot and appending the
// digit otherwise.

// ==========================================
// Time Complexity
// ==========================================
// O(n) where n is the length of the string `address`.
// (Since a valid IPv4 address has at most 15 characters, this effectively
// runs in O(1) constant time).

// ==========================================
// Space Complexity
// ==========================================
// O(n) for the StringBuilder storing the defanged IP address (effectively O(1)
// due to the fixed maximum length of an IPv4 address).

// ==========================================
// Trick to Remember
// ==========================================
// Use `StringBuilder` -> if `c == '.'` append `"[.]"`, else append `c`.