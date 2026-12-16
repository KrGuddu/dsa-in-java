/* Approach: Iterative In-place Duplicate Removal (Two Pointers)    [TC:O(n), AS:O(1)]
- i = Last unique node.
- j = Traversal pointer.

## Code Logic
1. Initialize i = head and j = head.next.
2. Traverse while j != null.
3. If i.data == j.data, skip duplicate by moving j forward.
4. Otherwise, connect i with j using next and prev.
5. Update i = j and move j forward.
6. Set i.next = null to remove remaining duplicate links.
7. Return head.


## Dry Run
Input: 10 <-> 10 <-> 20 <-> 20 <-> 30 <-> 40 <-> 40

Initial:
i = 10 (first node)
j = 10 (second node)


Iteration	i.data	j.data	Condition	    Action
1	        10	    10	    Equal	        Skip duplicate
2	        10	    20	    Not equal	    Connect 20
3	        20	    20	    Equal	        Skip duplicate
4	        20	    30	    Not equal	    Connect 30
5	        30	    40	    Not equal	    Connect 40
6	        40	    40	    Equal	        Skip duplicate
7	        40	    null	Loop ends	    Terminate list


Pointer movement:-
Iteration 1:
    i                       j
    |                       |
    v                       v
    10 <------------------- 10 <-> 20 <-> 20 <-> 30 <-> 40 <-> 40

    i.data == j.data
    j = j.next;


Iteration 2:
    i                             j
    |                             |
    v                             v
    10 <------------------------- 20 <-> 20 <-> 30 <-> 40 <-> 40

    i.data != j.data

    i.next = j;
    j.prev = i;
    i = j;
    j = j.next;


Ab i = 20 aur j = 20 (second occurrence) ho jayega.
Isi tarah traversal continue hoga.

Final Output:   null <- 10 <-> 20 <-> 30 <-> 40 -> null


## Why i.next=null at the end?
Suppose input: 10 <-> 10 <-> 10 <-> 20 <-> 20
Jab j duplicate nodes skip karta hai, toh original links automatically remove nahi hote.

Last unique node 20 ka next purane duplicate node ko point kar sakta hai.
i.next = null;

Ye last unique node ke baad ki remaining links terminate kar deta hai.

## Why j.prev = i?
Doubly linked list mein forward link ke saath backward link bhi update karna zaroori hai.
i.next = j;
j.prev = i;

Dono links synchronize rehte hain.
 */


//package LinkedList;
//public class RemoveDuplicatesFromDLL {
//    Node removeDuplicates(Node head) {
//        if (head == null) return null; //Edge Case
//        Node i = head;
//        // Node j = head;
//        Node j = head.next;         //Both start at the same node; better to start j=head.next, qki first node already unique list ka starting node hai.    ==>isse ek iteration kam chalege.
//
//        while (j != null) {
//            if (i.data == j.data) {
//                j = j.next;         // Skip duplicate
//            }
//            else {
//                i.next = j;         // Connect unique node
//                j.prev = i;         // Update backward link
//                i = j;              // Update last unique node
//                j = j.next;         // Move forward
//            }
//        }
//        i.next = null;              // Terminate list   [Remove remaining duplicate links [Means, Last unique node ke baad list terminate]]
//        return head;
//    }
//}
