/* Approach: Stack + Character Frequency Count      [TC:O(n), AS:O(n)]
Main idea: Stack mein character ke saath uska consecutive count bhi maintain karna hai. Jab count k ho jaye, us character group ko remove kar do.

## Approach explanation
Here Stack<int[]> stores two things:
- pair[0] → Character
- pair[1] → Consecutive occurrence count

Example:
Stack:
        ['d', 1]
        ['e', 2]
        ['b', 1]

Meaning:
- d occurs 1 time.
- e occurs 2 consecutive times.
- b occurs 1 time.


## Code logic
1. String ko traverse karo.
2. Current character ko Stack ke Top se compare karo.
3. Same hai → count increase karo.
4. Count k ho gaya → Pop the group.
5. Different hai → Character with count 1 push karo.
6. Finally, remaining characters ko StringBuilder mein append karke return karo.
6. Complexity


## Visual dry run
Input:
s = "deeedbbcccbdaa"
k = 3

Character	    Operation	                Stack (Bottom → Top)
d	            Push	                    d(1)
e	            Push	                    d(1), e(1)
e	            Count++	                    d(1), e(2)
e	            Count = 3, Pop	            d(1)
d	            Count++	                    d(2)
b	            Push	                    d(2), b(1)
b	            Count++	                    d(2), b(2)
c	            Push	                    d(2), b(2), c(1)
c	            Count++	                    d(2), b(2), c(2)
c	            Count = 3, Pop	            d(2), b(2)
b	            Count = 3, Pop	            d(2)
d	            Count = 3, Pop	            Empty
a	            Push	                    a(1)
a	            Count++	                    a(2)

Final Output: "aa"


## Why does this work?
Consider this important part:
    if (st.peek()[1] == k) {
        st.pop();
    }

Jab k consecutive characters complete ho jaate hain, poora group remove ho jata hai.

Important: Group remove hone ke baad previous character automatically Stack ke Top par aa jata hai. Isliye newly adjacent duplicates bhi automatically handle ho jaate hain.

## Complexity	Value
Time: O(n)
Auxiliary Space: O(n)

Each character is processed once, and each stack group is pushed and popped at most once.
 */


package Stacks;
import java.util.Stack;

public class RemoveAllAdjacentDuplicatesInStringII {
    //Approach: Stack + Character Frequency Count      [TC:O(n), AS:O(n)]
    public String removeDuplicates(String s, int k) {
        Stack<int[]> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!st.isEmpty() && st.peek()[0] == ch) {  // If current character matches stack top
                st.peek()[1]++;                         // Increase consecutive character count
                if (st.peek()[1] == k) {
                    st.pop();                           // Remove group when count reaches k
                }
            }
            else {
                st.push(new int[]{ch, 1});              // Store character and its count
            }
        }

        // Build final answer from remaining stack
        StringBuilder ans = new StringBuilder();
        for (int[] pair : st) {
            for (int i = 0; i < pair[1]; i++) {
                ans.append((char) pair[0]);             // Append character according to its count
            }
        }
        return ans.toString();
    }
}
