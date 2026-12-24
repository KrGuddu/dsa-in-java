/*
## Question Meaning?
Hame ek MyStack class implement karni hai jo Stack ki tarah behave kare, lekin internally sirf Queue ka use karna hai.

# Stack ke 4 operations implement karne hain:
Operation	    Meaning
push(x)	        Stack ke top par x insert karo
pop()	        Top element remove karke return karo
top()	        Top element return karo, remove mat karo
empty()	        Stack empty hai ya nahi check karo


# Main challenge:
- Queue follows FIFO (First In First Out).
- Stack follows LIFO (Last In First Out).

Humein Queue ka use karke Stack ka behaviour achieve karna hai.


## Complexity Comparison
Operation	            First Method	    Second Method
push()	                O(1)	            O(N)
pop()	                O(N)	            O(1)
top()	                O(N)	            O(1)
empty()	                O(1)	            O(1)
Auxiliary Space	        O(1)	            O(1)

Dono ki overall space complexity O(N) hai, kyunki Queue mein maximum N elements store ho sakte hain.


## Important observations
1. q.add(x) → Queue ke rear mein element add karta hai.
2. q.remove() → Front element remove karke return karta hai.
3. q.peek() → Front element return karta hai, remove nahi karta.
4. q.size() → Queue mein currently kitne elements hain.


## For Notes
- Method 1: Push cheap, Pop expensive.
- Method 2: Push expensive, Pop cheap.
- Dono methods Stack ka LIFO behaviour achieve karte hain.
- Dono mein single Queue use hui hai.

 */


package Queues;
import java.util.LinkedList;
import java.util.Queue;

//Approach1: Push karte time koi rearrangement nahi karna. Pop karte waqt Queue ke elements ko rotate karke last element ko front par lana hai.
// [Push O(1), Pop O(N)]        =>good
//public class ImplementStackUsingQueues {
//    Queue<Integer> q = new LinkedList<>();
//
//    public MyStack() {
//        // Constructor: Queue initially empty hai.
//    }
//    public void push(int x) { // O(1)
//        q.add(x);                                       // Element ko Queue ke rear mein insert karo.
//    }
//    public int pop() {                                  // O(N)
//        int n = q.size();
//        for (int i=1; i<=n-1; i++) q.add(q.remove());   // Last element ko chhodkar baaki sabko rear mein bhejo.
//        return q.remove();                              // Ab Stack ka top element Queue ke front par hai.
//    }
//    public int top() {                                  // O(N)
//        int n = q.size();
//        for (int i=1; i<=n-1; i++) q.add(q.remove());   // Last element ko chhodkar baaki sabko rotate karo.
//        int p = q.peek();                               // Front element hi Stack ka top hai.
//        q.add(q.remove());                              // Important: Element ko remove nahi karna, isliye use wapas rear mein add kar do.
//        return p;
//    }
//    public boolean empty() {                            // O(1)
//        return q.isEmpty();
//    }
//}


//Approach2: Is method mein push karte waqt hi new element ko Queue ke front par le aate hain. Isse Queue ka front hamesha Stack ka top rahega.
// [Push O(N), Pop O(1)]
//public class ImplementStackUsingQueues {
//    Queue<Integer> q = new LinkedList<>();
//
//    public MyStack() {
//        // Constructor: Queue initially empty hai.
//    }
//    public void push(int x) {                               // O(N)
//        q.add(x);                                           // Step 1: New element ko Queue ke rear mein add karo.
//        int n = q.size();
//        for (int i = 1; i <= n - 1; i++) q.add(q.remove()); // Step 2: New element ko front par lane ke liye baaki saare elements ko rotate karo.
//    }
//    public int pop() {                                      // O(1)
//        return q.remove();                                  // Front element hi Stack ka top hai.
//    }
//    public int top() {                                      // O(1)
//        return q.peek();                                    // Front element ko bina remove kiye return karo.
//    }
//    public boolean empty() {                                // O(1)
//        return q.isEmpty();
//    }
//}