/* Approach: HashMap (Frequency Count) + Monotonic Decreasing Stack (Right to Left)     [TC:O(N), SC:O(N)]

## Problem Logic
Har element ke liye uske right side mein pehla aisa element find karna hai jiski frequency current element ki frequency se greater ho.
- Frequency greater honi chahiye, value greater hona zaroori nahi.
- Agar koi element nahi mila → -1.

Example:
arr = [1, 1, 2, 3, 4, 2, 1]
Output = [2, 2, 1, 2, 2, 1, -1]

Frequency:
1 → 3 times
2 → 2 times
3 → 1 time
4 → 1 time


## Solution Steps:-
1. Create a HashMap to store the frequency of each element.
2. Count the frequency of every element in the array.
3. Create a Stack and initialize the answer array with -1.
4. Traverse the array from Right to Left.
5. Pop elements whose frequency is smaller than or equal to the current element's frequency.
6. If the stack is not empty, store st.peek() as the Next Greater Frequency Element.
7. Push the current element into the stack.
8. Convert the answer array into an ArrayList and return it.


## Dry Run
Input: arr = [1, 1, 2, 3, 4, 2, 1]

Frequency map:
1 → 3
2 → 2
3 → 1
4 → 1


Right to Left traversal:
Current	    Frequency	    Stack (bottom → top)	    Answer
1	        3	            [1]	                        -1
2	        2	            [1, 2]	                     1
4	        1	            [1, 2, 4]	                 2
3	        1	            [1, 2, 3]	                 2
2	        2	            [1, 2]	                     1
1	        3	            [1]	                        -1
1	        3	            [1]	                        -1

Output: [2, 2, 1, 2, 2, 1, -1]


## Interview Notes
Pattern: HashMap + Monotonic Stack
Traversal: Right to Left
Frequency: freq.get(arr[i])
Pop condition:  freq.get(st.peek()) <= freq.get(arr[i])
Answer: st.peek() if stack is not empty, otherwise -1.

## Important difference:
Problem	                    Comparison
Next Greater Element	    arr[i] >= st.peek()
Next Greater Frequency	    freq.get(arr[i]) >= freq.get(st.peek())

Yahan hum values compare nahi kar rahe, unki frequencies compare kar rahe hain.
 */


package Stacks;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;

public class NextElementWithGreaterFrequency {
    public ArrayList<Integer> nextFreqGreater(int[] arr) {
        int n = arr.length;

        HashMap<Integer, Integer> freq = new HashMap<>();
        Stack<Integer> st = new Stack<>();
        int[] nge = new int[n];
        Arrays.fill(nge, -1);

        for (int i = 0; i < n; i++) {                   // Step 1: Count frequency of every element.
            freq.put(arr[i], freq.getOrDefault(arr[i], 0) + 1);
        }
        for (int i = n - 1; i >= 0; i--) {              // Step 2: Traverse from Right to Left.
            while (st.size() > 0 && freq.get(st.peek()) <= freq.get(arr[i])) st.pop();  // Remove elements having smaller or equal frequency.
            if (st.size() > 0) nge[i] = st.peek();      // Stack top has the next element with greater frequency.
            st.push(arr[i]);                            // Push current element into stack.
        }

        ArrayList<Integer> ans = new ArrayList<>();     // Step 3: Convert int[] into ArrayList.
        for (int i = 0; i < n; i++) {
            ans.add(nge[i]);
        }
        return ans;
    }
}
