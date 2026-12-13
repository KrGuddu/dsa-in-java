/*
1. Question ki actual expectation
A Linked List is circular if:
    1. Last node ka next directly head ko point kare.
    2. Koi inner loop nahi hona chahiye.
    3. Empty Linked List bhi circular maani jayegi.
Important difference: Har cycle circular linked list nahi hoti.

2. Tumhare code mein problem kya hai?
Tumhara code kisi bhi cycle ko detect kar leta hai, chahe cycle head par end ho ya kisi middle node par.

Example:
Case 1: Actual Circular Linked List
        head
         |
         v
         2 -> 4 -> 6 -> 7 -> 5
         ^                   |
         |___________________|

        Expected: true

Case 2: Inner Loop (Not Circular)
        head
         |
         v
         2 -> 4 -> 6 -> 7 -> 5
                   ^         |
                   |_________|

        Expected: false
Tumhara Floyd algorithm Case 2 mein bhi true return karega.

3. Correct Approach: 2nd Approach   =>Is question ke liye Floyd's algorithm ki zaroorat nahi hai.

4. Dry Run
Example: 2 -> 4 -> 6 -> 7 -> 5 -> 2

Step	temp	Condition
1	    4	    Not null, not head
2	    6	    Not null, not head
3	    7	    Not null, not head
4	    5	    Not null, not head
5	    2	    temp == head, stop

Finally:
return temp == head; // true


5. Complexity Analysis
Complexity	Value	Reason
Time	    O(N)	At most N nodes visit
Space	    O(1)	Only one pointer

6. Floyd vs Direct Traversal
    Point	                            Floyd Algorithm	        Direct Traversal
    Detects any cycle	                Yes	                    No
    Checks cycle starts at head	        No	                    Yes
    Detects inner loop	                Yes	                    Yes (returns false)
    Extra pointers	                    2	                    1
    Suitable for this question	        Not directly	        Yes

Interview takeaway:
- Detect whether any cycle exists → Floyd's Cycle Detection.
- Check whether a linked list is circular with cycle returning to head → Direct Traversal.
- Don't confuse cycle detection with circular linked list validation.
 */


package LinkedList;
public class Check_LL_Is_Circular {
    //Floyd algorithm Approach      //Error in this code
    // boolean isCircular(Node head) {
    //     Node slow=head;
    //     Node fast=head;

    //     while(fast != null && fast.next != null){
    //         slow=slow.next;
    //         fast=fast.next.next;

    //         if(slow==fast) return true;
    //     }
    //     return false;
    // }


    //Correct Approach (Direct Traversal Approach): Check whether cycle returns to head         [TC:O(N), SC:O(1)]
    boolean isCircular(Node head) {
        if (head == null) return true;          // Empty list is circular
        Node temp = head.next;

        while (temp != null && temp != head) {  // Traverse until null or head
            temp = temp.next;
        }
        return temp == head;                    // True only if we reach head again
    }
}