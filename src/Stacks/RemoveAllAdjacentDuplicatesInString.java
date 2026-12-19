/* Aproach2/Pattern: Stack + Adjacent Duplicate Removal/Cancellation (or stack-based string reduction)   [TC: O(n), AS: O(n)]

## Main logic:
1. Traverse the string character by character.
2. Check whether Stack is empty.
3. If Stack's top equals current character, pop the top element.
4. Otherwise, push the current character.
5. Finally, construct the result from Stack and reverse it.

## Visual Dry Run
Input:
s = "abbaca"

i	    Current char	Operation	    Stack (Bottom → Top)
0	    a	            Push	        [a]
1	    b	            Push	        [a, b]
2	    b	            Pop	            [a]
3	    a	            Pop	            []
4	    c	            Push	        [c]
5	    a	            Push	        [c, a]

Final Stack
                TOP
                 |
                [a]
                [c]


Pop sequence: a → c

Reverse the result:
Output = "ca"


## Second Example – Important Case
Input: s = "azxxzy"

Current char	    Operation	    Stack
a	                Push	        [a]
z	                Push	        [a, z]
x	                Push	        [a, z, x]
x	                Pop	            [a, z]
z	                Pop	            [a]
y	                Push	        [a, y]

Output: "ay"


Notice: Removing xx makes z adjacent to another z, so those are also removed.
This is why Stack is useful: after popping, the previous character automatically becomes the new top.

## Complexity Analysis
TC: O(n)
AS: O(n)
Each character is pushed at most once and popped at most once.


## Interview Concept to Remember
Que: Why does Stack solve this problem?
Ans: Because removing adjacent duplicates can create new adjacent duplicates.

Example:
        I/p: abbaca
              ^^
        Step1: Remove bb
                aaca
                ^^
        Step2: Remove aa
        Final Ans: ca


Stack automatically handles these newly adjacent characters.
 */


package Stacks;
import java.util.Stack;

public class RemoveAllAdjacentDuplicatesInString {
    //Aproach2/Pattern: Stack + Adjacent Duplicate Removal/Cancellation (or stack-based string reduction)   [TC: O(n), AS: O(n)]
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!st.isEmpty() && st.peek() == ch) st.pop();     // If top matches current character, remove duplicate
            else st.push(ch);                                   // Otherwise, push current character
        }

        // Build final answer
        StringBuilder ans = new StringBuilder();
        while (!st.isEmpty()) {
            ans.append(st.pop());
        }
        return ans.reverse().toString();                        // Reverse to restore original character order
    }

    //Approach2: Two-Pointers (in-place character array)    [TC: O(n), AS: O(n)]    =>Best
//    public String removeDuplicates(String s) {
//
//    }
}
