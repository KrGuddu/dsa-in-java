//By sir    =>Not Optimized do not see this code, Must See Deletion_And_Reverse_In_LL_2

package LinkedList;

//class Node {
//    int data;
//    Node next;
//
//    Node(int x) {
//        data = x;
//        next = null;
//    }
//}

public class Deletion_And_Reverse_In_LL {
    // Function to reverse a circular linked list
    void reverseList(Node head) {
        Node prev = null;
        Node curr = head;
        Node fwd = null;

        while(curr!=null){
            fwd = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fwd;
        }
    }
    Node reverse(Node head) {
        Node tail = head;       //start traversing from head to find the actual tail
        while(tail.next!=head) tail = tail.next;
        tail.next = null;
        reverseList(head);
        head.next = tail;
        return tail;
    }


    // Function to delete a node from the circular linked list  [logic: convert circular ll to singly ll → delete targeted node → convert back to circular ll]
    Node deleteNode(Node head, int key) {
        Node tail = head;
        while(tail.next!=head) tail = tail.next;
        tail.next = null;

        if(head.data==key){ //if target is on head
            head = head.next;
            tail.next = head;
            return head;
        }

        //if target is on middle/tail
        Node temp = head;
        Node temp2 = head.next;
        while(temp2!=null){
            if(temp2.data == key){
                temp.next = temp2.next;
                break;
            }
            temp = temp.next;
            temp2 = temp2.next;
        }
        tail.next = head;
        return head;
    }
}


/*
// Function to reverse a circular linked list
Step1: Convert circular ll to singly ll
Step2: Reverse the list
Step3: Then, head.next=tail; return tail;           //tail is representing head of final ll

      [ Correct Logic: Reverse a Circular Linked List
        1. Convert Circular LL into Singly LL
           - Traverse until tail.next == head.
           - Set tail.next = null.
        2. Reverse the Singly LL
           - Apply the standard iterative reversal (prev, curr, next).
           - The original head becomes the tail.
           - The original tail becomes the new head.
        3. Convert Singly LL back into Circular LL
           - After reversal:
             - prev = new head (original tail).
             - head = original tail of the reversed list.
             - tail = original head of the reversed list.
           - Connect tail.next = prev.
           - Return prev.

        Note: head.next = tail; return tail;
        is correct only if your tail variable represents the new head and head represents the new tail.

        The clearer implementation is:
        // Step 3: Make the reversed list circular
        originalHead.next = newHead;
        return newHead;
       ]

# Example dry run
Before reversal:
10 -> 20 -> 30 -> 40
^                 |
|_________________|


After converting to singly LL:
10 -> 20 -> 30 -> 40 -> null


After reversal:
40 -> 30 -> 20 -> 10 -> null


After reconnecting:
40 -> 30 -> 20 -> 10
^                 |
|_________________|


Time Complexity: O(n)
Space Complexity: O(1)

Conclusion: Your 3-step approach is correct. Just be careful about distinguishing the original head, original tail, new head, and new tail.


// Function to delete a node from the circular linked list
Step1: Create a tail node and move tail to tails position and connect to null       ==>To make circular to singly ll
Step2: if head.val==key then head=head.next; and tail.next=head;                    ==>To delete specific node
Step3: temp=head; and k=head;        ==>Dono ko head par rakhe
       In while loop, if k==key then temp.next=k.next; (or, temp.next=temp.next.next;) and t.next=head;
 */