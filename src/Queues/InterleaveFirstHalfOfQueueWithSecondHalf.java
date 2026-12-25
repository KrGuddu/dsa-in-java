//Approach For Both Solution: Queue + Stack  [Or, Stack-based Reversal / Auxiliary Stack Approach]   [TC:O(N), As:O(N)]

package Queues;
import java.util.Queue;
import java.util.Stack;

public class InterleaveFirstHalfOfQueueWithSecondHalf {
    //For even number of elements so half is n/2
    public void rearrangeQueue(Queue<Integer> q) {
        int n = q.size();
        Stack<Integer> st = new Stack<>();

        for (int i=0; i<n/2; i++) st.push(q.remove());    // Step 1: Move first half into stack
        while (!st.isEmpty()) q.add(st.pop());            // Step 2: Put them back into queue
        for (int i=0; i<n/2; i++) st.push(q.remove());    // Step 3: Move first half to stack again

        while (!st.isEmpty()) {                           // Step 4: Interleave/Rearrangement
            q.add(st.pop());
            q.add(q.remove());
        }

        // Step 5: Reverse queue
        while (!q.isEmpty()) st.push(q.remove());
        while (!st.isEmpty()) q.add(st.pop());
    }


    //For odd number of elements so half is (n+1)/2     [1st half elements is: ceil(n/2), 2nd half elements is: floor(n/2)]
//    public void rearrangeQueue(Queue<Integer> q) {
//        int n = q.size();
//        int mid = (n+1)/2;
//        Stack<Integer> st = new Stack<>();
//
//        for (int i=0; i<mid; i++) st.push(q.remove());      // Step 1: Move first half into stack
//        while (!st.isEmpty()) q.add(st.pop());              // Step 2: Put stack elements back into queue
//        for (int i=0; i<mid; i++) st.push(q.remove());      // Step 3: Move first half into stack again
//
//        while (!st.isEmpty()) {                             // Step 4: Interleave
//            q.add(st.pop());
//            if (!q.isEmpty()) q.add(q.remove());
//        }
//
//        // Step 5: Reverse queue
//        while (!q.isEmpty()) st.push(q.remove());
//        while (!st.isEmpty()) q.add(st.pop());
//    }
}

