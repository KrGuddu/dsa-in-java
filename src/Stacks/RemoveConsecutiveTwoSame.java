/* Approach: Monotonic-style Stack / Adjacent Duplicate Removal/Cancellation        [TC:O(n), SC:O(n)]

## What does the question mean?
You are given a string. You need to repeatedly remove two adjacent and identical characters.
After removing a pair, the remaining characters may form new adjacent pairs. You must continue removing pairs until no more adjacent duplicates exist.
If the entire string becomes empty, return "-1".

Important: This is essentially the same problem as LeetCode 1047 – Remove All Adjacent Duplicates in String.


## Dry Run
Example 1:
    Input: "aaabbaaccd"

Step-by-step:
    aaabbaaccd
    ^^
    Remove aa

    bbaaccd
    ^^
    Remove bb

    aaccd
    ^^
    Remove aa

    ccd
    ^^
    Remove cc

    d

Output: "d"
Correction: The example's stated output "ad" is inconsistent with its own explanation. According to the described rules, the correct result is "d".


Example 2:
    Input: "aaaa"

    Remove aa → aa
    Remove aa → ""

    Output: "-1"


## How does the stack work?
Consider:
s = "abbaca"


Character	Stack before	Operation	Stack after
a	        Empty	        Push a	    a
b	        a	            Push b	    ab
b	        ab	            Pop b	    a
a	        a	            Pop a	    Empty
c	        Empty	        Push c	    c
a	        c	            Push a	    ca

Final answer: "ca"

Notice that after removing bb, the two a characters become adjacent and are also removed.


## Complexity Analysis
Complexity	Value	Reason
Time	    O(n)	Every character is pushed and popped at most once.
Space	    O(n)	Stack can store up to n characters.


## Pattern to remember
if (!st.isEmpty() && st.peek() == ch) st.pop();
else st.push(ch);

This is the Monotonic-style Stack / Adjacent Duplicate Cancellation pattern (not a traditional monotonic stack).

Learn this pattern properly before moving to LC 1209, where you need to maintain character frequencies along with the stack.
 */


package Stacks;
import java.util.Stack;

public class RemoveConsecutiveTwoSame {
    // Approach: Monotonic-style Stack / Adjacent Duplicate Removal/Cancellation        [TC:O(n), SC:O(n)]
    public String removePair(String s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!st.isEmpty() && st.peek() == ch) {     // If stack is not empty and top matches current character
                st.pop();                               // Remove the adjacent duplicate pair
            } else {
                st.push(ch);                            // Otherwise, push current character
            }
        }
        if (st.isEmpty()) return "-1";                  // If all characters are removed

        StringBuilder ans = new StringBuilder();        // Build the resulting string

        for (char ch : st) ans.append(ch);
        return ans.toString();
    }
}
