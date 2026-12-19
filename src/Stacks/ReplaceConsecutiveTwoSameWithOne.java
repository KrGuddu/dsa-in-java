/* consecutive characters: keeping one copy of each adjacent run
 Examples:
 • "aabb" → "ab"
 • "aabaa" → "aba"
 • "aaaa" → "a"
*/


/* Approach1: Stack-based Iterative Approach (or Greedy Stack Approach)      [TC: O(n), AS: O(n)]

## Main idea:
- If Stack is empty, push the character.
- If current character is different from Stack's top, push it.
- If both are same, skip the current character.
- Finally, construct the answer from Stack.


## Code Logic
1. Traverse the string character by character.
2. Check whether Stack is empty or its top differs from the current character.
3. If different, push the character.
4. If same, skip it.
5. Pop all characters into StringBuilder.
6. Reverse StringBuilder and return the result.


## Dry Run
Input: s = "aabaa"

i	    Current char	    Stack (Bottom → Top)	    Operation
0	    a	                [a]	                        Push
1	    a	                [a]	                        Skip
2	    b	                [a, b]	                    Push
3	    a	                [a, b, a]	                Push
4	    a	                [a, b, a]	                Skip


Final Stack:
                TOP
                 |
                [a]
                [b]
                [a]


Pop sequence: a → b → a

After reversing the generated string:
Output = "aba"


## Important Observation
Is problem mein consecutive duplicates ko remove karna hai, but non-consecutive duplicates ko nahi.
Example:
Input:  aabaa
Output: aba

a dobara aaya hai, lekin consecutive nahi hai, isliye woh retain hoga.

Interview tip: Is problem ko Stack ke bina bhi StringBuilder aur two-pointer approach se O(n) time mein solve kar sakte ho.
 */


package Stacks;
import java.util.Stack;

public class ReplaceConsecutiveTwoSameWithOne {
    // Approach1: Stack-based Iterative Approach (or Greedy Stack Approach)      [TC: O(n), AS: O(n)]
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (st.isEmpty() || st.peek() != ch) st.push(ch);   // Push if stack is empty or top is different
        }

        StringBuilder ans = new StringBuilder();                // Build final string
        while (!st.isEmpty()) {
            ans.append(st.pop());
        }
        return ans.reverse().toString();                        // Reverse because stack returns characters in reverse order
    }

    //Approach2: Two-pointer (Using StringBuilder)  =>Without Stack     [TC: O(n), AS: O(1)]
//    public String removeDuplicates(String s) {
//
//    }
}
