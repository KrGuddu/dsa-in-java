/* Approach: Monotonic Stack (Monotonically Decreasing Stack(Right to Left))      [TC: O(N), SC: O(N)]

## Problem kya keh raha hai?
Har element ke liye uske right side mein pehla greater element find karna hai.
- Greater element nahi mila → -1
- Equal element greater nahi hota.
- Answer same order mein return karna hai.

Example:
arr = [1, 3, 2, 4]

Element	    Right side	    Next Greater Element
1	        3, 2, 4	        3
3	        2, 4	        4
2	        4	            4
4	        None	        -1

Output: [3, 4, 4, -1]


## Solution Steps
1. Create an nge[] array to store the Next Greater Element of each element.
2. Initialize the last element's NGE as -1 and push the last element into the stack.
3. Traverse the array from Right to Left (n-2 to 0).
4. Pop all elements from the stack that are smaller than or equal to the current element (arr[i] >= st.peek()).
5. If the stack is empty, store -1; otherwise, store st.peek() as the NGE.
6. Push the current element into the stack.
7. Convert the nge[] array into an ArrayList and return it.


## Dry Run
Input: arr = [1, 3, 2, 4]

Hum Right to Left traverse karenge.
Step 1: Initial state
        nge = [_, _, _, -1]
        Stack = [4]

Stack ka rightmost element top par hota hai.

Step 2: i = n-2 = 4-2 = 2, arr[i] = 2
        Stack = [4]
        2 >= 4  → false

        nge[2] = 4
        Push 2

        nge   = [_, _, 4, -1]
        Stack = [4, 2]  <- TOP


Step 3: i = 1, arr[i] = 3
        Stack = [4, 2]  <- TOP

        3 >= 2  → true  → pop 2
        3 >= 4  → false

        nge[1] = 4
        Push 3

        nge   = [_, 4, 4, -1]
        Stack = [4, 3]  <- TOP


Step 4: i = 0, arr[i] = 1
        Stack = [4, 3]  <- TOP
        1 >= 3  → false

        nge[0] = 3
        Push 1

        nge   = [3, 4, 4, -1]
        Stack = [4, 3, 1]  <- TOP


Final Answer: [3, 4, 4, -1]


### Why do we use arr[i] >= st.peek()?
This is the most important condition.
    while (st.size() > 0 && arr[i] >= st.peek()) {
        st.pop();
    }


Suppose:
arr = [2, 5, 3, 4]


Hum 3 ke liye NGE find kar rahe hain.
Stack mein 4 hai, so:
3 >= 4 → false

Therefore, 4 is the NGE of 3.

But suppose stack mein 2 hai:
3 >= 2 → true
We pop 2, because 2 cannot be the next greater element for current 3.


## Remember:
- arr[i] > st.peek() bhi pop karega smaller elements ko, but equal elements ko nahi.
- arr[i] >= st.peek() smaller aur equal dono ko pop karega.
Equal element bhi greater nahi hota, isliye >= correct hai.


## Complexity Analysis
Complexity	        Value	Reason
Time	            O(N)	Every element is pushed and popped at most once.
Auxiliary Space	    O(N)	Stack and NGE array.
Result Space	    O(N)	ArrayList stores N answers.


## Interview Notes
Pattern: Monotonic Stack
Traversal: Right to Left
Stack: Decreasing (bottom to top)
Pop condition: arr[i] >= st.peek()
Answer: st.peek() if stack is not empty, otherwise -1.
Time Complexity: O(N)
Space Complexity: O(N)

One-line logic: Right to Left traverse karo, current element se smaller/equal elements stack se remove karo, top element NGE hoga, phir current element ko stack mein push kar do.
 */


package Stacks;
import java.util.ArrayList;
import java.util.Stack;

public class NextGreaterElement {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        int n = arr.length;
        int[] nge = new int[n];
        nge[n - 1] = -1;                                // Last element ke right mein koi element nahi hai, so store -1.

        Stack<Integer> st = new Stack<>();
        st.push(arr[n - 1]);                            // Last element ko stack mein push karo.

        for (int i = n - 2; i >= 0; i--) {              // Right to Left traversal.
            while (st.size() > 0 && arr[i] >= st.peek()) st.pop();      // Current element se chhote ya equal elements remove karo, kyunki ye NGE nahi ho sakte.
            if (st.size() == 0) nge[i] = -1;            // Stack empty hai to koi greater element nahi mila, so store -1.
            else nge[i] = st.peek();                    // Stack ka top hi next greater element hai.
            st.push(arr[i]);                            // Current element ko future elements ke liye push karo.
        }

        ArrayList<Integer> ans = new ArrayList<>(n);    // Array ko ArrayList mein convert karo.
        for (int i = 0; i < n; i++) {
            ans.add(nge[i]);
        }
        return ans;
    }
}


//Note: We can also use st.isEmpty() instead of st.size()>0 Both are same things

/* Solution Pattern:-
Right → Left
Pop smaller/equal
        ↓
Stack empty? → -1
        ↓
Otherwise → stack.peek()
        ↓
Push current
 */