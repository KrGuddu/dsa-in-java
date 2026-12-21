/* Approach: Monotonic Decreasing Stack + Left to Right Traversal       [TC:O(N), SC:O(N)]

## Problem Logic
Har element ke liye uske left side mein nearest greater element find karna hai.
- Greater element nahi mila → -1
- Equal element greater nahi hota.

Example:
arr = [1, 3, 2, 4, 5]
Output = [-1, -1, 3, -1, -1]


## Solution Steps:
1. Create an empty Stack and an ArrayList to store answers.
2. Traverse the array from Left to Right.
3. Pop all elements smaller than or equal to the current element (arr[i] >= st.peek()).
4. If the stack is empty, add -1 to the answer.
5. Otherwise, add st.peek() as the Previous Greater Element.
6. Push the current element into the stack.
7. Return the ArrayList.


## Dry Run
Input: arr = [1, 3, 2, 4]

Current	        Stack (bottom → top)	    Previous Greater
1	            [1]	                        -1
3	            [3]	                        -1
2	            [3, 2]	                     3
4	            [4]	                        -1

Output: [-1, -1, 3, -1]

Remember: Previous Greater Element mein Left to Right traversal hota hai, kyunki humein current element ke left side ka nearest greater element chahiye.
 */


package Stacks;
import java.util.ArrayList;
import java.util.Stack;

public class PreviousGreaterElement {
    public ArrayList<Integer> preGreaterEle(int[] arr) {
        int n = arr.length;

        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {                               // Traverse from Left to Right.
            while (st.size() > 0 && arr[i] >= st.peek()) st.pop();  // Remove smaller or equal elements.
            if (st.size() == 0) ans.add(-1);                        // If stack is empty, no previous greater element.
            else ans.add(st.peek());                                // Stack top is the previous greater element.
            st.push(arr[i]);                                        // Push current element for future elements.
        }
        return ans;
    }
}
