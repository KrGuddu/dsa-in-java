/* Approach: Monotonic Decreasing Stack + HashMap (Right to Left Traversal)     [TC:O(N+M), SC:O(N)]

## Problem Logic
- nums1 is a subset of nums2.
- For every element in nums1, find its Next Greater Element in nums2.
- If no greater element exists, return -1.

Example:
nums1 = [4, 1, 2]
nums2 = [1, 3, 4, 2]
Output = [-1, 3, -1]


## Solution Steps:
1. Create an empty Stack and HashMap.
2. Traverse nums2 from Right to Left.
3. Pop all elements smaller than or equal to the current element (nums2[i] >= st.peek()).
4. If stack is empty, store -1 in HashMap; otherwise, store st.peek() as NGE.
5. Push the current element into the stack.
6. Create an answer array of size nums1.length.
7. Traverse nums1 and get each element's NGE from the HashMap.
8. Return the answer array.


## 4. Complexity Analysis
Complexity	    Value
Time	        O(N + M)
Space	        O(N)

Where N = nums2.length and M = nums1.length.


## Remember the Pattern
Problem	                            Approach
GFG Next Greater Element	        Monotonic Stack
LC 503 Next Greater Element II	    Monotonic Stack + Circular Traversal
LC 496 Next Greater Element I	    Monotonic Stack + HashMap

Key difference in LC 496: First calculate NGE for every element of nums2 and store it in HashMap. Then use HashMap to find answers for nums1.
 */


package Stacks;
import java.util.HashMap;
import java.util.Stack;

public class NextGreaterElementI_LC496 {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n = nums2.length;

        Stack<Integer> st = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = n - 1; i >= 0; i--) {                              // Traverse nums2 from Right to Left.
            while (st.size() > 0 && nums2[i] >= st.peek()) st.pop();    // Remove smaller or equal elements.

            // Store NGE in HashMap.
            if (st.size() == 0) map.put(nums2[i], -1);
            else map.put(nums2[i], st.peek());
            st.push(nums2[i]);                                          // Push current element into stack.
        }
        int[] ans = new int[nums1.length];                              // Build answer for nums1 using HashMap.

        for (int i = 0; i < nums1.length; i++) {
            ans[i] = map.get(nums1[i]);
        }
        return ans;
    }
}
