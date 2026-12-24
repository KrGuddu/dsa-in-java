/* Approach: Queue + Simulation (Circular Rotation)         [TC:O(N×K), AS:O(N)]

## Question Meaning:
N players circular arrangement mein hain. Har Kth player eliminate hota hai. Humein find karna hai ki last mein kaunsa player survive karega.
i.e. Maan lo n players ek circle mein baithe hain, jinki numbering 1 se n tak hai.
- Counting player 1 se start hogi.
- Har baar k players count karne hain.
- Jis player ki counting k par complete hogi, woh game se eliminate ho jayega.
- Ab counting next player se dobara start hogi.
- Ye process tab tak chalega jab tak sirf 1 player remaining na bach jaye.
- Humein us last remaining player ka number return karna hai.

Example: n = 5, k = 3
Sol: 5 players circle mein baithe hain:
Players Circle: 1 2 3 4 5
Player 1 se counting start hogi. Har second player eliminate hoga.

Round-wise elimination:
1. Counting: 1 → 2. Player 2 eliminate.
2. Counting: 3 → 4. Player 4 eliminate.
3. Counting: 5 → 1. Player 1 eliminate.
4. Counting: 3 → 5. Player 5 eliminate.

Ab sirf Player 3 bacha hai.
Answer = 3


## Solution Steps:
The Queue represents players sitting in a circle.
- Initially, insert players from 1 to n into the Queue.
- While more than one player remains:
  1. Move the first k-1 players from front to rear.
  2. Remove the kth player (eliminated).
- Repeat until only one player remains.
- Return the last remaining player using q.peek().


## Complexity Analysis
Let n = number of players and k = counting number.

Complexity	            Value	    Explanation
Time	                O(N×K)	    At most N-1 rounds, each involving K operations
Auxiliary Space	        O(N)	    Queue stores N players

Note: More precisely, time complexity is O(N×K) for this simulation, not O(N).
 */


package Queues;
import java.util.LinkedList;
import java.util.Queue;

public class WinnerOfCircularGame {
    public int findTheWinner(int n, int k) {
        Queue<Integer> q = new LinkedList<>();
        for(int i=1; i<=n; i++){        // Step 1: Add all players to the Queue
            q.add(i);
        }
        while(q.size()>1){              // Step 2: Continue until only one player remains
            for(int i=1; i<=k-1; i++){  // Move first k-1 players from front to rear
                q.add(q.remove());
            }
            q.remove();                 // Eliminate/remove the kth player
        }
        return q.peek();                // Step 3: Return the winner
    }
}
