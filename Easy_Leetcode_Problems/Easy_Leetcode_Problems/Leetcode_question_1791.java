// ==========================================
// Logic
// ==========================================
// - In a valid star graph, the center node is connected to every other node,
//   meaning it appears in EVERY edge.
// - Therefore, we only need to compare the first two edges: `edges[0]` and `edges[1]`.
// - Whichever node from `edges[0]` also appears in `edges[1]` is the center node.

// ==========================================
// Algorithm
// ==========================================
// 1. Extract the nodes from the first edge: `a = edges[0][0]`, `b = edges[0][1]`.
// 2. Extract the nodes from the second edge: `c = edges[1][0]`, `d = edges[1][1]`.
// 3. If `a == c || a == d`, return `a`.
// 4. Otherwise, return `b`.

// ==========================================
// Java Code
// ==========================================
class Solution {
    public int findCenter(int[][] edges) {
        int a = edges[0][0], b = edges[0][1];
        int c = edges[1][0], d = edges[1][1];

        // Return the node common to both of the first two edges
        if (a == c || a == d) {
            return a;
        }
        return b;
    }
}

// ==========================================
// Dry Run
// ==========================================
// Example 1: edges = [[1, 2], [2, 3], [4, 2]]
// - a = 1, b = 2
// - c = 2, d = 3
// - Is a == c (1 == 2) or a == d (1 == 3)? False
// - Return b -> 2
//
// Example 2: edges = [[1, 2], [5, 1], [1, 3], [1, 4]]
// - a = 1, b = 2
// - c = 5, d = 1
// - Is a == c (1 == 5) or a == d (1 == 1)? True
// - Return a -> 1

// ==========================================
// Interview Explanation
// ==========================================
// Since a star graph has exactly one center node that connects to all other
// `n - 1` nodes, the center must be present in every edge. By simply checking
// which node is shared between the first two edges (`edges[0]` and `edges[1]`),
// we immediately find the center in O(1) time and O(1) space without building
// a graph or counting degrees.

// ==========================================
// Time Complexity
// ==========================================
// O(1) — Only the first two edges are inspected.

// ==========================================
// Space Complexity
// ==========================================
// O(1) — Only four integer variables are used.

// ==========================================
// Trick to Remember
// ==========================================
// Center appears in every edge -> compare `edges[0]` and `edges[1]` -> return the common node!