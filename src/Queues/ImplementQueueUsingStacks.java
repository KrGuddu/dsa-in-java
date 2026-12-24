/*
## Meaning of Question:
- Hame Stack data structure ka use karke Queue implement karni hai.
- Normally Queue FIFO follow karti hai (First In First Out), jabki Stack LIFO follow karta hai (Last In First Out).
- Hame Stack ki help se Queue ke 4 operations implement karne hain.

## Condition of Question:
- Sirf Stack ke operations use karne hain.
- Queue implement karne ke liye built-in Queue use nahi kar sakte.
- Stack ke through FIFO behaviour achieve karna hai.

## Required Operations
Method	        Question kya keh raha hai?
push(x)	        Queue ke rear mein element x insert karo.
pop()	        Queue ke front element ko remove karke return karo.
peek()	        Queue ka front element return karo, without removing it.
empty()	        Check karo Queue empty hai ya nahi.


Goal: Stack ki LIFO property ko handle karke Queue ka FIFO behaviour implement karna.
Interview: Implement a FIFO Queue using Stack data structure by supporting push, pop, peek and empty operations.
 */


/* Approach1: Two Stacks (Stack + Helper Stack)         =>good
Queue FIFO follow karti hai, jabki Stack LIFO follow karta hai.

In code:
- st → Elements store karta hai.
- helper → Temporarily elements store karta hai, taaki st ka bottom element access kar sakein.

Main concept: Queue ka front element Stack ke bottom mein hota hai. Isliye pop() aur peek() ke liye upper elements ko temporarily helper Stack mein transfer karna padta hai.


## Complexity Analysis
Method	            Time Complexity	        Reason
Constructor	        O(1)	                Initialize stacks
push()	            O(1)	                Direct stack push
pop()	            O(N)	                Transfer + restore
peek()	            O(N)	                Transfer + restore
empty()	            O(1)	                Check stack size

- Auxiliary Space: O(N) for both stacks combined.
 */


/* Approach2: Queue using two Stacks
Is method mein hum Stack ke bottom par Queue ka front element rakhte hain. Isliye pop() aur peek() directly bottom wale element par kaam kar sakte hain.
Queue ka rule FIFO hai: First In, First Out. Lekin Stack LIFO follow karta hai. Is code mein push() ke time elements ko temporarily helper mein shift karke naye element ko bottom par insert karte hain.

Dry run: push(10), push(20), push(30)
Yahan TOP se BOTTOM ki taraf elements dikha raha hoon.

1. push(10)
- st empty hai.
- 10 directly push hoga.
    st:     TOP -> 10
    helper: empty


2. push(20)
- st se 10 ko helper mein move kiya.
- 20 ko st mein push kiya.
- helper se 10 ko wapas st mein push kiya.
    st:     TOP -> 10 -> 20
    helper: empty


3. push(30)
- 10 aur 20 helper mein move honge.
- 30 ko st mein push karenge.
- 10 aur 20 ko wapas restore karenge.
    st:     TOP -> 10 -> 20 -> 30
    helper: empty


Ab operations:
Operation	Result	    st (TOP → BOTTOM)
peek()	    10	        10 → 20 → 30
pop()	    10	        20 → 30
pop()	    20	        30
peek()	    30	        30

Dekho, Queue ka FIFO rule maintain ho raha hai, kyunki sabse pehle insert hua 10 hi sabse pehle remove hua.
 */


/* Approach3: Queue using Two Stacks (Amortized O(1))       =>The best
### Is approach mein hum do stacks use karenge:
• input — new elements ko push karne ke liye.
• output — front element ko pop/peek karne ke liye.

Logic: Jab output empty ho, tab input ke saare elements ko output mein transfer kar do. Isse order reverse ho jayega aur queue ka front element output ke top par aa jayega.


### Dry Run
Operations:
        push(10)
        push(20)
        push(30)
        pop()
        peek()
        push(40)
        pop()


        Operation	    input(bottom → top)	    output(bottom → top)	    Result
        push(10)	    10	                    Empty	                    —
        push(20)	    10, 20	                Empty	                    —
        push(30)	    10, 20, 30	            Empty	                    —
        pop()	        Empty	                30, 20	                    10
        peek()	        Empty	                30, 20	                    20
        push(40)	    40                      30, 20	                    —
        pop()	        40	                    30	                        20


## Complexity Analysis
Operation	            Time Complexity
push()	                O(1)
pop()	                Amortized O(1)
peek()	                Amortized O(1)
empty()	                O(1)
Auxiliary Space	        O(N)


# Why Amortized O(1)?
Suppose we push N elements:
- Each element enters input exactly once.
- Each element transfers from input to output at most once.
- Each element is removed from output at most once.

Therefore, N elements ke liye total work O(N) hota hai, aur N operations par average cost O(1) hoti hai.

Important: Ek individual pop() ya peek() O(N) le sakta hai jab saare elements transfer karne padte hain. Lekin multiple operations ka average O(1) hota hai — isi ko Amortized O(1) kehte hain.
 */


package Queues;
import java.util.Stack;

//Approach1: Two Stacks (Stack + Helper Stack)             =>good
public class ImplementQueueUsingStacks {
    Stack<Integer> st = new Stack<>();
    Stack<Integer> helper = new Stack<>();

//    public MyQueue() {
//        /* This is an empty constructor of MyQueue and there is No need to write an empty constructor b/q Java automatically provide default constructor(jab ham koi constructor define nahi karte hai tab.)
//           Constructor kab useful hota hai: Jab object create hote hi kuch initialization karna ho. like
//            class MyQueue {
//                Stack<Integer> st;          //Yahan constructor st ko initialize kar raha hai.
//                public MyQueue() {
//                    st = new Stack<>();
//                }
//            }
//        */
//    }

    public void push(int x) {           // TC: O(1)
        st.push(x);                     // Add element at the top
    }
    public int pop() {                  // TC: O(n)
        while(st.size() > 1) {          // Move all elements except bottom to helper Stack
            helper.push(st.pop());
        }
        int front = st.pop();           // Remove bottom element (Queue front)
        while(helper.size() > 0) {      // Restore remaining elements to original Stack
            st.push(helper.pop());
        }
        return front;
    }
    public int peek() {                 // TC: O(n)
        while(st.size() > 1) {          // Move all elements except bottom to helper Stack
            helper.push(st.pop());
        }
        int front = st.peek();          // Get bottom element without removing it       =>Remember: yaha peek use kiya hai na ki pop
        while(helper.size() > 0) {      // Restore elements to original Stack
            st.push(helper.pop());
        }
        return front;
    }
    public boolean empty() {            // TC: O(1)
        return st.isEmpty();
    }
}


//Approach2: Queue using two Stacks
//public class ImplementQueueUsingStacks {
//    Stack<Integer> st = new Stack<>();
//    Stack<Integer> helper = new Stack<>();
//
//    public MyQueue() {
//        // No initialization required because both stacks are already created above.
//    }
//    public void push(int x) {           // O(n)
//        while(st.size() > 0) {          // Move all existing elements to helper to empty st.
//            helper.push(st.pop());
//        }
//        st.push(x);                     // Insert the new element at the bottom of st. This makes the oldest element remain at the top.
//        while(helper.size() > 0) {      // Restore all previous elements on top of the new element. Their original order is maintained.
//            st.push(helper.pop());
//        }
//    }
//    public int pop() {                  // O(1)
//        return st.pop();                // The oldest element is at the top, so remove it directly.
//    }
//    public int peek() {                 // O(1)
//        return st.peek();               // Return the oldest element without removing it.
//    }
//    public boolean empty() {            // O(1)
//        return st.size() == 0;          // Queue is empty when st has no elements.
//    }
//}



//Approach3: Queue using Two Stacks (Amortized O(1))        =>The best
//public class ImplementQueueUsingStacks {
//    Stack<Integer> input = new Stack<>();
//    Stack<Integer> output = new Stack<>();
//
//    public MyQueue() {
//    }
//
//    public void push(int x) {               // Add element at the rear of Queue             // O(1)
//        input.push(x);
//    }
//    public int pop() {                      // Remove and return front element              // Amortized O(1)
//        if(output.isEmpty()) {
//            while(!input.isEmpty()) {
//                output.push(input.pop());
//            }
//        }
//        return output.pop();
//    }
//    public int peek() {                     // Return front element without removing it     // Amortized O(1)
//        if(output.isEmpty()) {
//            while(!input.isEmpty()) {
//                output.push(input.pop());
//            }
//        }
//        return output.peek();
//    }
//    public boolean empty() {                // Check whether Queue is empty                 // O(1)
//        return input.isEmpty() && output.isEmpty();
//    }
//}



/* Kaunsa best hai?
Koi ek universally best nahi hai. Dono mein trade-off hai.
- 1st Method: Agar push() operations zyada hain aur pop() comparatively kam, toh better.
- 2nd Method: Agar pop() aur peek() operations zyada hain aur push() comparatively kam, toh better.
Interview point: Dono valid approaches hain. Lekin LeetCode 232 mein ek third, commonly preferred approach bhi hai: Two Stacks with Amortized O(1) operations. Usmein push() O(1) aur pop()/peek() amortized O(1) hote hain.

Revision note:
- 1st method = Costly pop() / peek()
- 2nd method = Costly push()
- Third method = Amortized O(1) for all three operations.
 */