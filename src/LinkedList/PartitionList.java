/* Approach: Linked List Partitioning  [Two Dummy Nodes + Two Separate Linked Lists]    TC: O(n), SC: O(1)
The code uses a technique called Linked List Partitioning. The main idea is to divide the original linked list into two separate lists based on condition t.val < x, and then connect both lists.
- List 1: Nodes having values smaller than x.
- List 2: Nodes having values greater than or equal to x.
- Finally, connect List 1 with List 2.

# Approach, TC and SC
    Property	        Explanation
    Approach	        Two Dummy Nodes / Two Linked Lists
    Technique	        Linked List Partitioning
    Traversal	        Single Pointer
    Time Complexity	    O(n)
    Auxiliary Space	    O(1)
    Stable	            Yes
 */

/* Solution logics:
1. create 2 dummy node (one for smaller, another for larger/equal) and initialize 3-pointers
2. run loop until original list node not reach at null
    1. Check, if list node value is smaller than target x then
        1. connect dummy node1 pointer(t1) to the list
        2. move t one step ahead
        3. move t1 one step ahead
    2. Otherwise,
        1. connect dummy node2 pointer(t2) to the list
        2. move t one step ahead
        3. move t2 one step ahead
   Note: yaha tak aane par t1 and t2 dono hi null par chala jayega
3. Connect both list
    1. connect dummy node1 tail to dummy node2 head
    2. connect dummy node2 tail to null
4. return new list head
 */

package LinkedList;
public class PartitionList {
    public ListNode partition(ListNode head, int x) {
        ListNode d1 = new ListNode(-1);
        ListNode d2 = new ListNode(-1);
        ListNode t1 = d1;               //for smaller value
        ListNode t2 = d2;               //for larger value
        ListNode t = head;              //t1, t2 and t travel karega

        while(t != null){
            if(t.val < x){
                t1.next = t;
                t1 = t1.next;
            }
            else{
                t2.next = t;
                t2 = t2.next;
            }
            t = t.next;
        }
        t1.next = d2.next;
        t2.next = null;
        return d1.next;
    }
}