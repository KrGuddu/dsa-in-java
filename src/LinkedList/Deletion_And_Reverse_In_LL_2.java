/*
Que: Deletion and Reverse in Circular Linked List  =>[Convert Circular LL → Singly LL → Delete → Circular LL]
Que: Deletion of Circular Linked List   =>[No need to convert in singly ll directly run delete operations.  (i.e.: Circular LL → Delete)]

# Function to reverse a circular linked list
Step1: Convert circular ll to singly ll
Step2: Reverse the list
Step3: Reconnect circular link

# Function to delete a node from the circular linked list
Step1: Handle empty list and single node
Step2: If target is head then Find tail, Update head and Reconnect
Step3: Otherwise(target is middle/tail) Initialize temp, Travel until temp reach at head, If target found then delete/skip, Otherwise move temp.
Step4: Return head;
 */


/* Que: Reverse a Circular Linked List
   Approach Name: Convert → Reverse → Reconnect (Iterative Reversal)       [TC: O(n), SC: O(1)]
   Pattern/Technique: Iterative 3-Pointer Manipulation (In-place Reversal) [prev, curr, fwd].

## Code Logic:
1. Convert Circular LL into Singly LL
    - Initialize tail = head.
    - Traverse until tail.next == head.
    - Set tail.next = null.
2. Reverse the Singly LL
    - Apply standard iterative reversal using (prev, curr, fwd).
    - Original head becomes the new tail.
    - Original tail becomes the new head.
    - prev represents the new head after reversal.
3. Convert Singly LL back into Circular LL
    - newHead = prev (original tail).
    - originalHead = head (original head, now the new tail).
    - Connect originalHead.next = newHead.
    - Return newHead.

## Visual Dry Run
Before reversal:
    10 -> 20 -> 30 -> 40
    ^                 |
    |_________________|


After converting to singly LL: 10 -> 20 -> 30 -> 40 -> null
After reversal: 40 -> 30 -> 20 -> 10 -> null

After reconnecting:
    40 -> 30 -> 20 -> 10
    ^                 |
    |_________________|


Important: Variable naming
    Variable	Meaning after reversal
    prev	    New head (original tail)
    head	    New tail (original head)
    tail	    Original tail (new head)

Therefore, both approaches are correct:
Approach 1: Using original tail
    head.next = tail;
    return tail;

Approach 2: Using returned new head (recommended)
    Node newHead = reverseList(head);
    head.next = newHead;
    return newHead;

Recommendation: Use Approach 2. It makes the code logic clearer because newHead explicitly represents the head after reversal.
 */


/* Que: Delete a node from the circular linked list
   Approach Name: Direct Traversal and Pointer Manipulation        [TC: O(n), SC: O(1)]
   Pattern/Technique: Traversal using Previous Pointer (temp) and Node Skipping.

## Code logic:
1. Handle empty list (head == null).
2. Handle single node (head.next == head).
3. If target is head:
   - Find tail (tail.next == head).
   - Update head (head = head.next).
   - Reconnect (tail.next = head).
4. Otherwise:
   - Initialize temp = head (previous node).
   - Traverse until temp.next == head.
   - If temp.next.data == key, skip/delete target (temp.next = temp.next.next).
   - Otherwise move temp.
5. Return head.


## Dry Run – Delete Middle Node
Input:
    10 -> 20 -> 30 -> 40
    ^                 |
    |_________________|

key = 30


Initially: temp = head;   // 10

Iteration 1:     10 -> 20 -> 30 -> 40
                 T

temp.next.data = 20, which is not equal to 30.
Move: temp = temp.next;     // 20


Iteration 2:    10 -> 20 -> 30 -> 40
                       T

temp.next.data = 30, so target found.
Execute:    temp.next = temp.next.next;

Result:
    10 -> 20 -> 40
    ^            |
    |____________|


## Dry Run – Delete Tail Node
Input:
    10 -> 20 -> 30 -> 40
    ^                 |

    key = 40


Initially: temp = head; // 10


Traversal:
Iteration	temp	temp.next	Condition
2	        20	    30	        False
1	        10	    20	        False
3	        30	    40	        True

Execute: temp.next = temp.next.next;
Now 30.next points to head.

Result:
    10 -> 20 -> 30
    ^            |
    |____________|


4. Important Concepts to Remember
    Case	                Main operation
    Empty list	            return null
    Single node	            return null if matched
    Head deletion	        Find tail, update head, reconnect tail
    Middle deletion	        Skip target node
    Tail deletion	        Previous node points to head
    Key not found	        Return original head

5. Complexity Analysis
TC: O(n)
AS: O(1)
 */


package LinkedList;
//Approach: Break → Process → Reconnect (BPR)     [TC: O(n), AS: O(1)]      [Note: BPR is a descriptive name, not a universally standardized DSA algorithm name.]
public class Deletion_And_Reverse_In_LL_2 {
    // Reverse singly list
    Node reverseList(Node head) {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node fwd = curr.next;  // Store next node
            curr.next = prev;      // Reverse link
            prev = curr;           // Move prev
            curr = fwd;            // Move curr
        }
        return prev;               // New head
    }

    // Reverse circular linked list     [To reverse circular ll first convert circular to singly ll then reverse then convert back to circular ll   (i.e.: Circular ll → Singly ll → Reverse → Circular ll)]
    Node reverse(Node head) {
        if (head == null || head.next == head) return head;     // Empty or single-node list
        Node tail = head;
        while (tail.next != head) {         // Step 1: Find original tail
            tail = tail.next;
        }
        tail.next = null;                   // Step 2: Convert circular LL to singly LL
        Node newHead = reverseList(head);   // Step 3: Reverse singly LL
        head.next = newHead;                // Step 4: Reconnect circular link
        return newHead;
    }


    // Function to delete a node from the circular linked list      [Convert Circular LL → Singly LL → Delete → Circular LL]    [Note: jab original circular ll ko convert kiye bina delete karna ho to sirf ye logic use kare   =>isse original ll ko change nhi hoga]
    Node deleteNode(Node head, int key) {
        if (head == null) return null;              // Handle empty ll.
        if (head.next == head) {                    // Handle single node
            if (head.data == key) return null;
            return head;
        }

        // Case 1: Delete the head node [Means, If target is on head]
        if (head.data == key) {
            Node tail = head;                       // Find the tail
            while (tail.next != head) tail = tail.next;
            head = head.next;                       // Move head to the next node
            tail.next = head;                       // Maintain circular connection
            return head;
        }

        // Case 2: Delete a node other than head (on middle/tail)   [Means, If target is on middle/tail]
        Node temp = head;
        while (temp.next != head) {                 // Traverse until temp.next becomes head. // This prevents going outside the circular list.
            if (temp.next.data == key) {
                temp.next = temp.next.next;         // Delete temp.next
                return head;
            }
            temp = temp.next;                       //Otherwise, move temp
        }
        return head;                                // Key was not found
    }
}
