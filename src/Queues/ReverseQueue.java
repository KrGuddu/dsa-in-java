/*
## Approach: Queue + Stack (LIFO)       [TC:O(N), AS:O(N)]
- Queue follows FIFO (First In First Out).
- Stack follows LIFO (Last In First Out).

Hum Queue ke saare elements Stack mein push karenge. Phir Stack se pop karke wapas Queue mein add karenge. Isse order reverse ho jayega.


## Solution Logic
1. Create an auxiliary Stack.
2. Remove all elements from Queue and push them into Stack.
3. Pop all elements from Stack and add them back to Queue.
4. Return the reversed Queue.


## Complexity Analysis
Complexity	            Value	    Reason
Time Complexity	        O(N)	    N push + N pop operations
Auxiliary Space	        O(N)	    Stack stores all N elements
 */


package Queues;
import java.util.Queue;
import java.util.Stack;

public class ReverseQueue {
    public Queue<Integer> reverseQueue(Queue<Integer> q) {
        Stack<Integer> st = new Stack<>();
        while(q.size()>0){// Step 1: Remove all elements from Queue and push into Stack
            st.push(q.remove());
        }
        while(st.size()>0){// Step 2: Pop elements from Stack and add back to Queue
            q.add(st.pop());
        }
        return q;
    }
}
