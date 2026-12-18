/* Insert/push an element at the bottom of a stack without using an extra stack.    [It uses Approach: Recursion + Backtracking]    [TC: O(n, AS: O(n) — Recursion call stack]

## Code Logic
1. Check if stack is empty.
2. If empty, push the given element.
3. Otherwise, pop the top element and store it.
4. Recursively call pushAtBottom() until the stack becomes empty.
5. During backtracking, push all stored elements back.


## Visual Dry Run
Initial Stack:
                   TOP
                    |
                  | 40 |
                  | 30 |
                  | 20 |
                  | 10 |
                  ------


Step 1: Recursive calls (Popping)
        pop() → 40
        pop() → 30
        pop() → 20
        pop() → 10
        Stack is EMPTY


Step 2: Base case
        st.push(50);

               TOP
                |
              | 50 |
              ------


Step 3: Backtracking (Restoring)
        push(10)
        push(20)
        push(30)
        push(40)


Final Stack:
       TOP
        |
      | 40 |
      | 30 |
      | 20 |
      | 10 |
      | 50 |
      ------

Java Stack output: [50, 10, 20, 30, 40]


## Short Dry run:
For: [10, 20, 30, 40] → push 50 at bottom
1. Pop 40
2. Pop 30
3. Pop 20
4. Pop 10
5. Stack becomes empty → push 50
6. Backtracking → push 10
7. Push 20
8. Push 30
9. Push 40
Final: [50, 10, 20, 30, 40]


## Important Concepts
    Concept	            Explanation
    Recursion	        Repeatedly calling the same method
    Base Case	        Stops recursion when stack is empty
    Backtracking	    Restores popped elements
    pop()	            Removes the top element
    push()	            Inserts an element at the top

Important distinction: Your reverse() method also works, but it uses pushAtBottom() to reverse the stack recursively. It is not inherently bad; it is simply less efficient than an iterative reversal if an auxiliary stack is allowed.
Interview takeaway: pushAtBottom() is a classic recursion + backtracking problem. Understand how elements are removed during recursive calls and restored during backtracking.
 */


package Stacks;
import java.util.Stack;

public class PushAtBottom {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10); // bottom
        st.push(20);
        st.push(30);
        st.push(40); // top
        int ele = 50;
        System.out.println(st);             //o/p: [10, 20, 30, 40]
        pushAtBottom(st,ele);
        System.out.println(st);             //o/p: [50, 10, 20, 30, 40]

//        reverse(st);
//        System.out.println(st);
    }
    private static void reverse(Stack<Integer> st) {                      //By recursion method       =>Bad, not recommended
        if(st.size()<=1) return;          //Base case
        int top = st.pop();               //1st Step: last element ko nikalkar top me store kar liye
        reverse(st);                      //2nd Step: magic se reverse kar liye
        pushAtBottom(st,top);             //3rd Step: last(jo ki top me store tha) element ko bottom me and then reversed element ko ko dal diya
    }
    private static void pushAtBottom(Stack<Integer> st, int ele) {          //By normal method  =>Good
        if(st.size()==0){           //Step3: Base case                      =>jab stack empty ho gaya tab dalo.
            st.push(ele);
            return;
        }
        int top = st.pop();         //Step1: Remove and store top element             ==>stack ki ek elements ko nikalkar top me store kar diye
        pushAtBottom(st,ele);       //Step2: Go until stack becomes empty [Recursively reach bottom]   //pushAtBottom() recursively keeps popping elements until the stack becomes empty. At that point, it pushes ele, and during backtracking it restores all popped elements.     //ye line bar bar chalega jabtak stack khali na ho jaye.
        st.push(top);               //Step4: Backtrack: Restore removed element        =>fir ek-ek karke savi elements ko bapas se top se stack me dal rhe hai
    }
}
