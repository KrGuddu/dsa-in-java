/*
Left Rotation: First k nodes move to the end
Right Rotation: Last k nodes move to the beginning

Example: list= 10 <-> 20 <-> 30 <-> 40 <-> 50   ,   (k = 2):
Left Rotation: 30 <-> 40 <-> 50 <-> 10 <-> 20
Right Rotation: 40 <-> 50 <-> 10 <-> 20 <-> 30
 */

/* Approach: Iterative In-place Rotation (Pointer Manipulation) [Breaking and Reconnecting Links]    [TC: O(n), AS: O(1)]
Que. Meaning: Iss problem mein DLL ko left side se k nodes rotate karna hai.
     i.e. DLL ko left rotate karna hai by k nodes. First k nodes ko list ke end mein move karna hai by breaking and reconnecting links.

Example:
Input:  10 <-> 20 <-> 30 <-> 40 <-> 50      k = 2
Output: 30 <-> 40 <-> 50 <-> 10 <-> 20


## Main Logic:
1. kth node find karo
2. kth.next ko new head banao and list break karo
3. old tail ko old head se connect karo (Both next & prev connection)
4. new head ko return karo

1. Find kth node
2. Create a new head on kth.next

## Code Logic:
1. getLength():
    1. Initialize len = 0.
    2. Traverse DLL until head == null.
    3. Increment len for every node.
    4. Return len.
2. rotateDLL():
    1. If list is empty, single node, or k == 0, return head.
    2. Calculate length using getLength().
    3. Update k = k % len; if k == 0, return head.
    4. Find the original tail by traversing till tail.next == null.
    5. Traverse to the kth node using curr.
    6. Store curr.next as newHead.
    7. Break the link between kth node and new head:
       - curr.next = null
       - newHead.prev = null
    8. Connect original tail with original head:
       - tail.next = head
       - head.prev = tail
3. Return newHead.


## Dry Run
Original DLL:   null <- 10 <-> 20 <-> 30 <-> 40 <-> 50 -> null
Input: head = 10, k = 2

Step 1: Find length and tail
After traversal: len = 5, tail = 50


Step 2: Handle k
k = k % len;
k = 2 % 5 = 2


Step 3: Find kth node
Traversal:
i = 1: curr = 10
i = 2: curr = 20

Now: curr = 20


Step 4: Find new head
Node newHead = curr.next;
So, newHead = 30


Now our pointers:
        head                    newHead                  tail
         |                         |                       |
         v                         v                       v
        10 <-> 20                  30 <-> 40 <-> 50


Step 5: Break the list
- 20.next = null
- 30.prev = null

Result:
null <- 10 <-> 20
null <- 30 <-> 40 <-> 50 -> null


Step 6: Connect tail with old head
tail.next = head;
head.prev = tail;

- 50.next = 10
- 10.prev = 50

Result:
         ┌─────────────────────┐
         |                     |
         v                     |
null <- 30 <-> 40 <-> 50 <-> 10 <-> 20 -> null


Step 7: Return new head
Final Output:   null <- 30 <-> 40 <-> 50 <-> 10 <-> 20 -> null
 */


//package LinkedList;
//public class RotateDLL_Left {
//    int getLength(Node head) {      // Calculate length of DLL
//        int len = 0;
//        while (head != null) {
//            len++;
//            head = head.next;
//        }
//        return len;
//    }
//
//    public Node rotateDLL(Node head, int k) {
//        if (head == null || head.next == null || k == 0) return head;
//        int len = getLength(head);
//
//        // Handle k >= length
//        k = k % len;
//        if (k == 0) return head;
//
//        // Find original tail
//        Node tail = head;           //We can also use temp=head but recommended to use tail. B/q In DLL tail actually represent last node. Also for better Code readability.
//        while (tail.next != null) {
//            tail = tail.next;
//        }
//
//        // Find kth node
//        Node curr = head;
//        for (int i = 1; i < k; i++) {
//            curr = curr.next;
//        }
//
//        // Store new head
//        Node newHead = curr.next;
//
//        // Break the list
//        curr.next = null;
//        newHead.prev = null;
//
//        // Connect old tail with old head
//        tail.next = head;
//        head.prev = tail;
//
//        return newHead;
//    }
//}


// Must complete question on Right rotation