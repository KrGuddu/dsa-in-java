//When interviewer said "you can only use stack here".      =>By Sir

/* Approach For Both Solution: Queue + Stack  [Or, Stack-based Reversal / Auxiliary Stack Approach]       [TC:O(N), As:O(N)]

----------------------- For Even Numbers of Interleaving [gfg specific] ------------------------
## Meaning of Question?
- You are given a queue containing 2N elements.
- You need to rearrange it by alternating elements from the first half and second half.

Example:
Input: q = [1, 2, 3, 4, 5, 6]

First half  = [1, 2, 3]
Second half = [4, 5, 6]

Output: q = [1, 4, 2, 5, 3, 6]


Basically:
- Take 1 element from the first half.
- Take 1 element from the second half.
- Repeat until all elements are interleaved.


### Dry Run
q = [1, 2, 3, 4, 5, 6]
n = 6
n/2 = 3

Step 1: Move first half into Stack: Remove first 3 elements from Queue and push into Stack.
        Queue: [4, 5, 6]
        Stack: [3, 2, 1]     (TOP → BOTTOM)     =>Stack reverses the order of the first half.


Step 2: Put Stack elements back into Queue: Pop all elements and add them to the rear of Queue.
        Queue = [4, 5, 6, 3, 2, 1]
        Stack = []


Step 3: Move first half into Stack again: Remove first 3 elements again.
        Queue = [3, 2, 1]
        Stack = [6, 5, 4]  (TOP → BOTTOM)       =>Stack reverses the order


Step 4: Interleave/Rearangement     =>This is the most important step.
        Each iteration:
        1. Pop one element from Stack and add it to Queue.
        2. Remove one element from Queue and add it to the rear.

        Iteration	    Stack (top first)	    Queue
        Initial	        6, 5, 4	                3, 2, 1
        1	            5, 4	                2, 1, 6, 3
        2	            4	                    1, 6, 3, 5, 2
        3	            Empty	                6, 3, 5, 2, 4, 1


Step 5: Reverse Queue: Move all Queue elements into Stack and then push them back into Queue.
        Final result:
        Queue = [1, 4, 2, 5, 3, 6]


## Complexity Analysis
Let N be the total number of queue elements.
    Operation	    Time Complexity
    Step 1	        O(N)
    Step 2	        O(N)
    Step 3	        O(N)
    Step 4	        O(N)
    Step 5	        O(N)

- Time Complexity: O(N)
- Auxiliary Space: O(N) — Stack stores up to N/2 elements.


-------------------------------- Interleaving of odd number elements --------------------------
Note: first half mein ceil(n/2) elements aur second half mein floor(n/2) elements honge.
Example:
Input: q = [1, 2, 3, 4, 5]

First half  = [1, 2, 3]
Second half = [4, 5]

Output: q = [1, 4, 2, 5, 3]

Yaani extra element first half mein rahega aur end mein aa jayega.


------------------------------------------------------------
Important difference:
1. Even number
int mid = n/2;

2. Odd number (extra element in first half)
int mid = (n+1)/2;

 */


package Queues;
import java.util.Queue;
import java.util.Stack;

//For even number of elements so half is n/2
public class RearrangeQueue_2 {
    public Queue<Integer> rearrangeQueue(Queue<Integer> q) {
        int n = q.size();
        Stack<Integer> st = new Stack<>();

        for(int i=1; i<=n/2; i++){      // Step 1: Move first half into stack
            st.push(q.remove());
        }
        while(st.size()>0){             // Step 2: Put them back into queue
            q.add(st.pop());
        }

        for(int i=1;i<=n/2;i++){        // Step 3: Move first half to stack again
            st.push(q.remove());
        }
        while(st.size()>0){             // Step 4: Interleave/Rearrangement
            q.add(st.pop());
            q.add(q.remove());
        }

        // Step 5: Reverse queue
        while(q.size()>0){
            st.push(q.remove());
        }
        while(st.size()>0){
            q.add(st.pop());
        }
        return q;
    }
}


//For odd number of elements so half is (n+1)/2
//public class RearrangeQueue_2 {
//    public Queue<Integer> rearrangeQueue(Queue<Integer> q) {
//        int n = q.size();
//        Stack<Integer> st = new Stack<>();
//
//        for(int i=1; i<=(n+1)/2; i++){      // Step 1: Move first half into stack
//            st.push(q.remove());
//        }
//        while(st.size()>0){                 // Step 2: Put them back into queue
//            q.add(st.pop());
//        }
//
//        for(int i=1;i<=(n+1)/2;i++){        // Step 3: Move first half to stack again
//            st.push(q.remove());
//        }
//        while(st.size()>0){                 // Step 4: Interleave/Rearrangement
//            q.add(st.pop());
//            q.add(q.remove());
//        }
//
//        // Step 5: Reverse queue
//        while(q.size()>0){
//            st.push(q.remove());
//        }
//        while(st.size()>0){
//            q.add(st.pop());
//        }
//        return q;
//    }
//}