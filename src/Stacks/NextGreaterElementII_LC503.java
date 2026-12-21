/* Optimized Approach: Monotonic Decreasing Stack + Circular Array Traversal (Virtual Doubling) [Right to Left]      [TC:O(N), SC:O(N)]
   Also called:
   - Next Greater Element Pattern
   - Stack Simulation using 2N Traversal


## Problem kya keh raha hai?
Normal Next Greater Element mein hum sirf right side check karte hain.
But Next Greater Element II mein array circular hai.

Matlab:
- Current element ke right side mein greater element find karo.
- Agar right side mein nahi mila, toh array ke starting elements bhi check karo.
- Maximum n-1 next elements check karne hain.
- Agar greater element nahi mila, return -1.

Example:
arr = [1, 2, 1]
Output = [2, -1, 2]


## Solution Steps:
1. Create an nge[] array and initialize all elements with -1.
2. Create an empty stack to maintain potential greater elements.
3. Traverse the array twice from Right to Left (2*n-1 to 0) to simulate circular traversal.
4. Calculate the actual index using i % n.
5. Pop all elements smaller than or equal to the current element (arr[idx] >= st.peek()).
6. If i < n and stack is not empty, store st.peek() as the NGE.
7. Push the current element into the stack.
8. Return the nge[] array.


## Dry Run
Input: arr = [1, 2, 1]


Virtual traversal:
Original:  [1, 2, 1]
Traversal: [1, 2, 1, 1, 2, 1]
            0  1  2  3  4  5


We traverse from index 5 to 0.
i	    idx = i % n	    Current	    NGE
5	    2	            1	        -1
4	    1	            2	        -1
3	    0	            1	         2
2	    2	            1	         2
1	    1	            2	        -1
0	    0	            1	         2

Final output: [2, -1, 2]


## Complexity
- Time Complexity: O(N) — each element is pushed and popped at most once in the 2N traversal.
- Space Complexity: O(N) — stack and answer array.


## Interview Notes
Problem	                                    Traversal
LC 496 – Next Greater Element I	            Right to Left
GFG – Next Greater Element	                Right to Left
LC 503 – Next Greater Element II	        2N to 0 (Circular)

Key difference: LC 503 mein circular nature handle karne ke liye 2 * n traversal aur i % n use hota hai.
 */


package Stacks;
import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElementII_LC503 {
    /* Approach1: Monotonic Decreasing Stack + Circular Array Traversal (Virtual Doubling) [Right to Left]    [TC:O(N), SC:O(N)]
       Logical Error in initialization [ for(int i=n-1;i>=0;i--) st.push(arr[i]); ]
       Isse stack mein poora array push ho jayega.
       Problem: Jab second loop start hoga, toh current element ke liye stack mein khud current element aur unnecessary elements bhi ho sakte hain.
       Isse circular traversal ka correct order maintain nahi hota.
    */
    // public int[] nextGreaterElements(int[] arr) {
    //     int n = arr.length;
    //     int[] nge = new int[n];
    //     Stack<Integer> st = new Stack<>();
    //     for(int i=n-1;i>=0;i--){
    //         st.push(arr[i]);
    //     }
    //     for(int i=n-1; i>=0; i--){
    //         while(st.size()>0 && arr[i]>=st.peek()) st.pop();
    //         if(st.size()==0) nge[i] = -1;
    //         else nge[i] = st.peek();
    //         st.push(arr[i]);
    //     }
    //     return nge;
    // }


    //Optimized Approach: Monotonic Decreasing Stack + Circular Array Traversal (Virtual Doubling) [Right to Left]    [TC:O(N), SC:O(N)]
    public int[] nextGreaterElements(int[] arr) {
        int n = arr.length;
        int[] nge = new int[n];

        Stack<Integer> st = new Stack<>();
        Arrays.fill(nge, -1);                                       // Initialize all answers with -1.

        for (int i=2*n-1; i>=0; i--) {                                  // Traverse the array twice to handle circular nature.
            int idx = i % n;                                            // Get actual array index using modulo.
            while (st.size() > 0 && arr[idx] >= st.peek()) st.pop();    // Remove smaller or equal elements.
            if (i < n && st.size() > 0) nge[idx] = st.peek();           // Store NGE only during the first traversal.
            st.push(arr[idx]);                                          // Push current element.
        }
        return nge;
    }
}
