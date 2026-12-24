/* Approach: Stack + Queue (LIFO + FIFO)       [TC:O(N), AS:O(N)]

## Complexity Analysis
Complexity	        Value	    Explanation
Time Complexity	    O(N)	    K push operations + K pop operations + (N-K) rotations
Auxiliary Space	    O(K)	    Stack stores the first K elements

Detailed Time Complexity:
- Step 1: O(K)
- Step 2: O(K)
- Step 3: O(N-K)

Total: O(K) + O(K) + O(N-K) = O(N+K) = O(N)
 */


/* Important edge cases
q = [1,2,3,4,5], k = 3
→ [3,2,1,4,5]

q = [1,2,3,4,5], k = 5
→ [5,4,3,2,1]

q = [1,2,3,4,5], k = 7
→ [1,2,3,4,5]

So the key check is:
if(k > q.size()) return q;

Revision point: Before removing k elements, always ensure k <= queue.size().
 */


package Queues;
import java.util.Queue;
import java.util.Stack;

//It will give runTimeError b/q edge case       =>The runtime error is because k>q.size().
//public class Reverse_First_K_Elements_In_Queue {
//    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {
//        Stack<Integer> st = new Stack<>();
//        for(int i = 0; i < k; i++) st.push(q.remove());     // 1. First K elements -> Stack
//        while(st.size() > 0) q.add(st.pop());               // 2. Stack -> Queue
//
//        // 3. Remaining elements ko end me shift karo
//        int n = q.size() - k;
//        for(int i = 0; i < n; i++) q.add(q.remove());
//        return q;
//    }
//}


//Approach: Stack + Queue (LIFO + FIFO)         [TC:O(N), AS:O(N)]        =>Use edge case to handle error
public class Reverse_First_K_Elements_In_Queue {
    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {
        int n = q.size();
        if(k<0 || k>n) return q;                //Edge Case: If k is greater than queue size   //Handle invalid k values (k<0): If k=0 or k=1, the Queue remains unchanged.
        Stack<Integer> st = new Stack<>();

        for(int i=0; i<k; i++) {                //Step1. Put first K elements into stack
            st.push(q.remove());
        }
        while(st.size() > 0) {                  //Step2. Put them back into queue in reverse order
            q.add(st.pop());
        }
        for(int i=0; i<n-k; i++) {              //Step3. Move remaining elements to the back
            q.add(q.remove());
        }
        return q;
    }
}
