/* Approach 1: Iterative In-place Reversal (Three Pointers: pre, curr, fwd)     [TC: O(n), SC: O(1)]    =>Recommended
## Dry Run
Original list:  null <- 10 <-> 20 <-> 30 <-> 40 -> null

Initial:
pre  = null
curr = 10
fwd  = null

Iteration	    curr	    fwd	        curr.next	    curr.prev	    pre
1	            10	        20	        null	        20	            10
2	            20	        30	        10	            30	            20
3	            30	        40	        20	            40	            30
4	            40	        null	    30	            null	        40

Final list:
null <- 40 <-> 30 <-> 20 <-> 10 -> null

Return:
return pre; // 40 (new head)


# Kya pre ki jagah prev likh sakte ho?
Technically haan, lekin tab local variable aur node field ka naam same hoga. Isse confusion ho sakta hai. pre ya previous better naming hai.
 */


/* Approach 2: Iterative In-place Reversal (Pointer Swapping: prev and next)      [TC: O(n), SC: O(1)]
Is problem mein doubly linked list ko reverse karna hai. Har node ke next aur prev pointers ko swap karna hoga.

Main logic:
1. curr ko head se initialize karo.
2. Har node ke next aur prev pointers swap karo.
3. Swap ke baad curr ko uske naye prev (original next) par move karo.
4. Jab curr == null ho jaye, updated head return karo.

Code logic (short format)
1. Initialize curr = head and temp = null.
2. Swap curr.prev and curr.next.
3. Move curr to curr.prev (original next).
4. Repeat until curr == null.
5. Update head using temp.prev and return head.

Original list (i/p):              null <- 10 <-> 20 <-> 30 <-> 40 -> null
After swapping pointers (o/p):    null <- 40 <-> 30 <-> 20 <-> 10 -> null

## Dry Run
Original Doubly Linked List:
null <- 10 <-> 20 <-> 30 <-> 40 -> null


1. Initialisation
DLLNode curr = head;
DLLNode temp = null;


Initially:
            curr
             |
             v
            [10] <-> [20] <-> [30] <-> [40] -> null

            temp = null


2. First iteration (Node 10)
Code:
temp = curr.prev;
curr.prev = curr.next;
curr.next = temp;
curr = curr.prev;


Step 1: temp = curr.prev
temp = null


Step 2: curr.prev = curr.next
10.prev = 20


Step 3: curr.next = temp
10.next = null


Step 4: curr = curr.prev
curr = 20


Updated pointers:
       curr
        |
        v
null <- 10       20 <-> 30 <-> 40


Node 10 ke dono pointers reverse ho gaye.


3. Second iteration (Node 20)
Initially:
curr = 20


Step 1: temp = curr.prev
temp = 10


Step 2: curr.prev = curr.next
20.prev = 30


Step 3: curr.next = temp
20.next = 10


Step 4: curr = curr.prev
curr = 30


Updated pointers:
                  curr
                   |
                   v
null <- 10 <- 20   30 <-> 40


4. Third iteration (Node 30)
Initially:
curr = 30


Step 1: temp = curr.prev
temp = 20


Step 2: curr.prev = curr.next
30.prev = 40


Step 3: curr.next = temp
30.next = 20


Step 4: curr = curr.prev
curr = 40


Updated pointers:
                         curr
                          |
                          v
null <- 10 <- 20 <- 30    40


5. Fourth iteration (Node 40)
Initially:
curr = 40


Step 1: temp = curr.prev
temp = 30


Step 2: curr.prev = curr.next
40.prev = null


Step 3: curr.next = temp
40.next = 30


Step 4: curr = curr.prev
curr = null


Updated pointers:
40 <-> 30 <-> 20 <-> 10 -> null


6. Loop terminate hone ke baad
Ab curr == null, isliye loop terminate.

Ab head update hoga:
if (temp != null) {
    head = temp.prev;
}


Currently:
temp = 30
temp.prev = 40
head = 40


Final Output
null <- 40 <-> 30 <-> 20 <-> 10 -> null


Complete Dry Run Table
Iteration	    curr (before)	    temp	    curr.prev (after)	    curr.next (after)	    curr (after)
1	            10	                null	    20	                    null	                20
2	            20	                10	        30	                    10	                    30
3	            30	                20	        40	                    20	                    40
4	            40	                30	        null	                30	                    null


Sabse important concept
Ye line samajhna zaroori hai:
curr = curr.prev;


# Why curr.prev, not curr.next?
Kyunki humne just pehle prev aur next ko swap kiya hai.

Example:
    Before swapping:
    10.prev = null
    10.next = 20

    After swapping:
    10.prev = 20
    10.next = null

Isliye curr.prev use karne par hum original next node par pahunchte hain.

Interview revision line: Swap prev and next of every node, move using the updated prev, and finally update the head to the last processed node.
 */


//package LinkedList;
//class Node {
//    int data;
//    Node next;
//    Node prev;
//
//    Node(int data) {
//        this.data = data;
//        this.next = null;
//        this.prev = null;
//    }
//}
//
//public class Reverse_Doubly_LL {
//    //Approach 1: Iterative In-place Reversal (Three Pointers: pre, curr, fwd)    [TC: O(n), SC: O(1)]    =>Recommended: B/q, Isme temp.prev se new head calculate karne ki zarurat nahi hai. pre directly new head ko point karta hai. head == null hone par bhi ye code safely null return karega.
//    public Node reverse(Node head) {
//        Node pre = null;         //here we can't use prev because prev is a pointer.
//        Node curr = head;
//        Node fwd = null;
//        while(curr!=null){
//            fwd = curr.next;    // Store original next node
//            curr.next = pre;    // Reverse next pointer
//            curr.prev = fwd;    // Reverse prev pointer     //Added Extra line => Doubly ll reversal, singly ll reversal jaisa hi hai bas ek extra line curr ko prev se connect karne ke liye use kar rhe hai      //Que: What is difference b/w pre vs prev=> Qki generally DLL me prev ek pointer hota hai (just like curr.next), isliye previous ko pre se denote karte hai, aur koe major reason nhi hai. [In DLL: prev is a pointer of Node, pre is a locally declared pointer variable]
//            pre = curr;         // Move pre forward
//            curr = fwd;         // Move curr forward
//        }
//        return pre;
//    }
//
//    //Approach 2: Iterative In-place Reversal (Pointer Swapping: prev and next)      [TC: O(n), SC: O(1)]
//     public Node reverse(Node head) {
//         if (head == null || head.next == null) return head;
//         Node temp = null;
//         Node curr = head;
//
//         while (curr != null) {
//             // Swap next and prev pointers
//             temp = curr.prev;          // Store previous node
//             curr.prev = curr.next;     // Swap prev with next
//             curr.next = temp;          // Swap next with prev
//
//             curr = curr.prev;          // Move to the next node (original next)
//         }
//         return temp.prev;
//     }
//}
