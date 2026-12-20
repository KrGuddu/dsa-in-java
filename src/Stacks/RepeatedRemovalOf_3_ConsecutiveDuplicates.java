/* Approach: Stack + Frequency Counting           [TC:O(n), SC:O(n)]
Related LeetCode Problem: LC 1209 – Remove All Adjacent Duplicates in String II (with k = 3).

We maintain a stack containing:
- Character
- Consecutive frequency of that character

## What does the question mean?
You are given a string s. You need to:
    1. Find exactly 3 consecutive identical characters.
    2. Remove all 3 characters.
    3. Join the remaining parts of the string.
    4. Check again because removing a group may create a new group of 3 identical characters.
    5. Repeat until no more groups can be removed.
    6. If the string becomes empty, return "-1".
Important: Remove exactly 3 characters, not just 2 and not 4.

# Example
Consider:
s = "aaabbbccc"

Removal process:
    aaabbbccc
    ^^^
    Remove aaa

    bbbccc
    ^^^
    Remove bbb

    ccc
    ^^^
    Remove ccc

    ""

Output: -1


## Dry Run
Input: s = "aaabbbccc"


Character	    Stack operation	    Stack
a	            Push a(1)	        a(1)
a	            Increment	        a(2)
a	            Count = 3, pop	    Empty
b	            Push b(1)	        b(1)
b	            Increment	        b(2)
b	            Count = 3, pop	    Empty
c	            Push c(1)	        c(1)
c	            Increment	        c(2)
c	            Count = 3, pop	    Empty

Final stack: Empty
Output: -1


# Another important example: Chain reaction
Consider: s = "abcccbaaa"


Process:
    abcccbaaa

    Remove ccc

    ab baaa

    Remove aaa

    abba

    No group of 3 remains.


Output:
        abb a
    Or "abba".

The stack handles newly adjacent groups automatically.


## Complexity Analysis
Complexity	Value	Reason
Time	    O(n)	Each character is processed once
Space	    O(n)	Stack stores character-frequency pairs


## Important learning: GFG vs LeetCode 1209
These two problems use almost the same logic.

Feature	                GFG Three Consecutive Duplicates	    LC 1209
Removal condition	    3 consecutive same characters	        k consecutive same characters
Group size	            Fixed: 3	                            Variable: k
Data structure	        Stack	                                Stack
Frequency tracking	    Yes	                                    Yes


My recommendation: Solve GFG Three Consecutive Duplicates first, then LC 1209. Once you understand how to store character frequency in a stack, LC 1209 becomes a generalization of this problem.
One correction about your supplied example: The first example has inconsistencies in its explanation. For s = "aabbbaccddddc", there is no "aaa" at the beginning. Applying the stated rule of removing exactly three consecutive identical characters gives "aacc" as the final result.
 */


package Stacks;
import java.util.Stack;

public class RepeatedRemovalOf_3_ConsecutiveDuplicates {
    // Approach: Stack + Frequency Counting           [TC:O(n), SC:O(n)]
    public String reducedString(String s) {
        Stack<int[]> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!st.isEmpty() && st.peek()[0] == ch) {      // If stack is not empty and top character matches
                st.peek()[1]++;                             // Increase consecutive character count
                if (st.peek()[1] == 3) st.pop();            // Remove group when count becomes exactly 3
            } else {
                st.push(new int[]{ch, 1});                  // Store character and its frequency
            }
        }
        if (st.isEmpty()) return "-1";                      // If all characters are removed

        StringBuilder ans = new StringBuilder();            // Build final string

        for (int[] pair : st) {
            for (int j = 0; j < pair[1]; j++) {
                ans.append((char) pair[0]);
            }
        }
        return ans.toString();
    }
}
