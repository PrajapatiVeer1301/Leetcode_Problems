// ## LOGIC:
// Alice starts by removing exactly 10 stones.
// After every turn, the required number of stones decreases by 1.
// Use a boolean variable to track whose turn it is.
// If a player cannot remove the required stones, that player loses.
// If it is Bob's turn when the game ends, Alice wins.

// ## ALGORITHM:
// 1. Initialize stones = 10.
// 2. Initialize aliceTurn = true.
// 3. Run a while loop while n >= stones.
// 4. Subtract stones from n.
// 5. Decrease stones by 1.
// 6. Change the turn from Alice to Bob or Bob to Alice.
// 7. Return !aliceTurn because the current player loses.

// ## CODE:

class Solution {
    public boolean canAliceWin(int n) {

        int stones = 10;
        boolean aliceTurn = true;

        while (n >= stones) {
            n -= stones;
            stones--;

            aliceTurn = !aliceTurn;
        }

        return !aliceTurn;
    }
}

// ## DRY RUN:
// Input: n = 12
//
// Step 1: Alice removes 10 stones.
// Remaining = 12 - 10 = 2
// Next turn = Bob
//
// Step 2: Bob needs to remove 9 stones.
// But only 2 stones are remaining.
// Bob cannot make a move.
//
// Alice wins.
// Output: true
//
// Example 2:
// Input: n = 1
//
// Alice needs 10 stones.
// Only 1 stone is available.
// Alice cannot make a move.
//
// Alice loses.
// Output: false

// ## INTERVIEW EXPLANATION:
// I use a simulation approach.
// Alice starts by removing 10 stones.
// After every successful move, the required number of stones
// decreases by 1 and the turn changes.
// When a player cannot make a move, that player loses.
// If it is Bob's turn when the game ends, Alice wins.
// Therefore, I return !aliceTurn.

// ## TIME COMPLEXITY:
// O(1)
// At most 10 iterations are needed because n <= 50.

// ## SPACE COMPLEXITY:
// O(1)
// Only two variables are used.

// ## TRICK TO REMEMBER:
// Alice: 10, 8, 6, 4, 2
// Bob:    9, 7, 5, 3, 1
//
// The player who cannot make a move loses.
// Return !aliceTurn to check whether Alice wins.