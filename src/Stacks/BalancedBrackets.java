/* Approach: Stack-based Parentheses Matching

## Min logic: Ek stack create karo then stack me string characters ko push karo then stack and string ko compare karo agar valid hai to true otherwise false return karo.

## Balanced Brackets (Main Idea):
Opening bracket → push into Stack
Closing bracket → top bracket se match karo

## Code logic:
1. String ki length n check karo.
   - n odd → false
   - Even → continue.
2. Ek Stack<Character> banao.
3. String ko left → right traverse karo.
4. Agar opening bracket (, [, { hai:
   - Stack me push() karo.
5. Agar closing bracket ), ], } hai:
   - Stack empty hai → false
   - Stack ke top ko peek() karo.
   - top aur current closing bracket matching pair hain:
     - pop() karo.
   - Match nahi karte → false
6. Loop complete hone ke baad:
   - Stack empty → true
   - Stack non-empty → false


## Dry Run
Input:
s = "{[()]}"


i	    ch	    Operation	        Stack (Bottom → Top)
0	    {	    Push	            {
1	    [	    Push	            { [
2	    (	    Push	            { [ (
3	    )	    Match, Pop	        { [
4	    ]	    Match, Pop	        {
5	    }	    Match, Pop	        Empty

Final condition:
return st.isEmpty();  // true

Output: true


## Important Test Cases
Input	    Output	    Reason
{[()]}	    true	    All brackets match
()	        true	    Valid pair
([)]	    false	    Incorrect order
(((	        false	    Unclosed brackets
)))	        false	    No opening bracket
{[(])}	    false	    Mismatched brackets
""""""	    true	    Empty string is balanced


## Complexity Analysis
Time:	O(n)	=> Each character processed once
Space:	O(n)	=> Stack can store up to n/2 opening brackets

## Why do we use Stack here?
Because brackets must close in reverse order of opening.
Example:
Opening:  (  [  {
Closing:  }  ]  )

The last opened bracket { must close first. This is exactly the LIFO principle of Stack.

One small optimization: sameStyle() can be replaced with direct conditions, but your helper method is perfectly fine and makes the code readable.
 */


package Stacks;
import java.util.Stack;

public class BalancedBrackets {
    public boolean isBalanced(String s) {
        int n = s.length();
        if(n%2 == 1) return false;                              // Odd length cannot be balanced

        Stack<Character> st = new Stack<>();

        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(ch=='(' || ch=='[' || ch=='{') st.push(ch);      // Opening bracket: push into stack //Also we can use isbalanced properties.
            else{ // ch closing bracket hua to
                if(st.size()==0) return false;                  // No opening bracket available in stack     //or use: st.isEmpty()
                char top = st.peek();                           // Check top opening bracket
                if(sameStyle(top,ch)) st.pop();                 // Matching pair: remove opening bracket
                else return false;
            }
        }
        return (st.size()==0);                                  //or use: st.isEmpty()  // Stack must be empty at the end
    }
    static boolean sameStyle(char a, char b) {
        if(a=='(' && b==')') return true;
        if(a=='[' && b==']') return true;
        if(a=='{' && b=='}') return true;
        return false;
    }
}


//Solution of Error mistake: Yaha single string('') use ho rha hai na ki back-tick(``).