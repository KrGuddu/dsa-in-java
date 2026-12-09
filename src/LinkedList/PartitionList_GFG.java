/* Approach: Three Dummy Nodes / Three-Way Partitioning    TC: O(n), SC: O(1)
The code uses a technique called Linked List Partitioning. The main idea is to divide the original linked list into two separate lists based on condition t.val < x, and then connect both lists.
- List 1: Nodes having values smaller than x.
- List 2: Nodes having values greater than or equal to x.
- Finally, connect List 1 with List 2.

# Solution Logics – Three Dummy Nodes
1. Create 3 dummy nodes (one for smaller, one for equal, another for greater) and initialize 4 pointers:
   - t1 = d1 → Smaller values (< x)
   - t2 = d2 → Equal values (== x)
   - t3 = d3 → Greater values (> x)
   - t = head → Traverse original list.
2. Run loop until the original list pointer t reaches null.
   1. First, store the next node:
      - next = t.next (save original next before changing links).
   2. Check if t.data < x, then:
      - Connect t1.next to the current node t.
      - Move t1 one step ahead.
   3. Otherwise, if t.data == x, then:
      - Connect t2.next to the current node t.
      - Move t2 one step ahead.
   4. Otherwise (t.data > x):
      - Connect t3.next to the current node t.
      - Move t3 one step ahead.
   5. Move t to the saved next node.
   Note: Loop terminate hone par t null par pahuch jayega, while t1, t2 and t3 respective lists ke last nodes (tails) par honge.
3. Connect all three lists:
   1. Connect smaller list tail to equal list head if available; otherwise connect it to greater list head.
   2. Connect equal list tail to greater list head.
   3. Connect greater list tail to null (to avoid unwanted connections/cycles).
4. Return the new list head

   Note: If the smaller partition is empty, t1 is still pointing to d1, and the connection step makes d1.next point to the first available partition.
*/

/* Why 2-dummy node approach get an Error:
Ans: This problem is expecting the nodes in ascending order within the two partitions, whereas 2-dummy node code preserves their original relative order.
My o/p: 6 1 5 3 9 9 7 7 9 7 9
Expected o/p: 6 1 5 3 7 7 7 9 9 9 9

B/q of that i'm using Three dummy node + Three pointers approach


# Important point: Whenever you create multiple separate linked lists, always consider these edge cases:
1. First partition is empty.
2. Middle partition is empty.
3. Last partition is empty.
4. All partitions are empty (if empty input is permitted).

Our mistake was not in traversing or partitioning. It was assuming that all three partitions would contain at least one node.
*/

//package LinkedList;
//public class PartitionList_GFG {
//    public Node partition(Node head, int x) {
//        Node d1 = new Node(-1);     // smaller
//        Node d2 = new Node(-1);     // equal
//        Node d3 = new Node(-1);     // greater
//
//        Node t1 = d1;
//        Node t2 = d2;
//        Node t3 = d3;
//
//        Node t = head;
//
//        while (t != null) {
//            Node next = t.next;       // save original next
//
//            if (t.data < x) {
//                t1.next = t;
//                t1 = t1.next;
//            } else if (t.data == x) {
//                t2.next = t;
//                t2 = t2.next;
//            } else {
//                t3.next = t;
//                t3 = t3.next;
//            }
//            t = next;
//        }
//
//        // Connect all three lists  =>getting error
//        // t1.next = d2.next;
//        // t2.next = d3.next;
//        // t3.next = null;
//        // return d1.next;
//
//        // Connect three partitions
//        t1.next = (d2.next != null) ? d2.next : d3.next;
//        t2.next = d3.next;
//        t3.next = null;
//
//        // Return first non-empty partition
//        if(d1.next != null) return d1.next;
//        if(d2.next != null) return d2.next;
//        return d3.next;
//    }
//}