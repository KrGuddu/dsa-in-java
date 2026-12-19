/* Que: Reverse a Stack using Recursion
Approach1: Recursion + Insert at Bottom              [TC: O(n²), AS: O(n) recursion stack]           =>Interview Important       =>If extra space is not allowed then use this approach
Important: This approach reverses the stack without using an extra stack or array.


## Code Logic
1. pop() → Remove the top element.
2. reverse() → Reverse the remaining stack recursively.
3. insertAtBottom() → Insert the removed element at the bottom.
4. Repeat until all elements are reversed.


## Dry Run
Initial stack (bottom → top):
    4
    3
    2
    1
  -----


After reverse(st):
    1
    2
    3
    4
  -----
 */

/* Approach2: Using ArrayList (Better Time Complexity)      [TC: O(n), AS: O(n) - using an extra space]     =>If extra space is allowed then use this approach
If extra space is allowed, we can achieve O(n) time.
Why this: qki ham stack ko reverse nhi kar skte hai but ArrayList ko kar skte hai.

## Code Logic:
1. Remove element from stack and store in ArrayList
2. Then, Store back ArrayKist to stack (in same order).

## Dry Run
Initial Stack (Bottom → Top):
    4  <- TOP
    3
    2
    1  <- BOTTOM
  -----

(Bottom → Top representation: [1, 2, 3, 4])

Step 1: Pop elements from Stack and store in ArrayList      =>(Stack LIFO follow karta hai, isliye sabse pehle Top element 4 pop hoga)
    Operation	    Stack (Bottom → Top)	ArrayList (arr)
    Initial         [1, 2, 3, 4]	        []
    pop() → 4       [1, 2, 3]	            [4]
    pop() → 3       [1, 2]	                [4, 3]
    pop() → 2       [1]	                    [4, 3, 2]
    pop() → 1       []	                    [4, 3, 2, 1]

(Note: Yahan Collections.reverse(arr) nahi karna hai kyunki arr pehle hi reverse order [4, 3, 2, 1] mein aa chuka hai.)


Step 2: Push elements from ArrayList back into Stack        =>(Loop arr ke index 0 se 3 tak chalega: 4, 3, 2, 1)
    Operation	    Stack (Bottom → Top)	    Note
    Initial         []	                        Stack abhi khali hai
    push(4)         [4]	                        4 sabse niche (Bottom) gaya
    push(3)         [4, 3]	                    3 uske upar aaya
    push(2)         [4, 3, 2]	                2 uske upar aaya
    push(1)         [4, 3, 2, 1]	            1 sabse upar (Top) aaya



Final Reversed Stack (Bottom → Top)
    1  <- TOP
    2
    3
    4  <- BOTTOM
  -----

(Bottom → Top representation: [4, 3, 2, 1] — Stack successfully reverse ho gaya!)

Interview recommendation: If the question specifically asks to reverse a stack using recursion without an extra data structure, use the first approach. If extra space is allowed, ArrayList gives better time complexity.
 */

/*
## Complexity Analysis
    Approach	            Time Complexity	    Extra Data Structure	Recursion Stack Space
    Recursion Approach      O(N²)	            O(1)	                O(N)
    ArrayList Approach      O(N)	            O(N)	                O(1)
 */


package Stacks;
import java.util.*;

public class ReverseStack {
    //Approach1: Recursion + Insert at Bottom              [TC: O(n²), AS: O(n) recursion stack]           =>Interview Important       =>If extra space is not allowed then use this approach
    public void reverse(Stack<Integer> st) {
        if (st.isEmpty()) return;       // Base case: Stack is empty
        int x = st.pop();               // Remove top element
        reverse(st);                    // Reverse remaining stack
        insertAtBottom(st, x);          // Insert removed element at bottom
    }
    void insertAtBottom(Stack<Integer> st, int x) {
        if (st.isEmpty()) {             // Base case: Insert when stack is empty
            st.push(x);
            return;
        }
        int temp = st.pop();            // Remove top element temporarily
        insertAtBottom(st, x);          // Find bottom position
        st.push(temp);                  // Restore removed element
    }


    //Approach2: Using ArrayList     [TC: O(n), AS: O(n) - using an extra space]     =>If extra space is allowed then use this approach
//    public void reverse(Stack<Integer> st) {
//        ArrayList<Integer> arr = new ArrayList<>();
//
//        while (!st.isEmpty()) {         //Step1: Store all stack elements     //Sabse pahle check karege kya stack khali hai, agar khali nhi hai to remove karo. Means, jabtak stack khali nhi ho jata tabtak tabtak stack se element remove karo and array ke under push karte jao.
//            arr.add(st.pop());
//        }
//        // Collections.reverse(arr);    //Reverse the arraylist  =>not use this b/q element already reversed store in arraylist.
//        for (int x : arr) {             //Step2: Push elements back   //Then, array se element ko nikalkar stack ke under push kar denge.
//            st.push(x);
//        }
//    }
}
