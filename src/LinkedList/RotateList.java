/* Approach: Fast & Slow Pointers   [Length + Fast & Slow Pointers + Link Reconnection]    [TC: O(n), SC: O(1)]
   - Circular Linked List approach (or adapted fast-slow approach)

# Linked-List Rotation:
    - For Right Rotation: n-k nodes ke baad break karo.     => for(int i=1;i<=k+1;i++)
    - For Left Rotation: k nodes ke baad break karo.        => for(int i=0;i<=k;i++)
    - Dono mein old tail ko old head se connect karo.

# Ek important trick – Right aur Left ka relation
Same linked list ke liye:
             Left Rotation(k) = Right Rotation(n-k)        where, n = length of list
        Aur: Right Rotation(k) = Left Rotation(n-k)

Example: n = 5, k = 2
- Right rotate by 2 = Left rotate by 3.
- Left rotate by 2 = Right rotate by 3.

# Code logic
1. Find length of list and store it in rotateRight/rotateLeft method
2. Remove unnecessary rotations also check k == 0 if yes then return head
3. Initialize slow and fast pointers
4. Move fast k+1 steps ahead
5. Move both pointers together to Find new tail
6. Store the new head
7. Break the original list
8. Find old tail of second part
9. Connect old tail to old head
10. Return new head
Warning: Don't forget to Add Edge Case (empty list and single-node list)


Interview mein main logic:
"First, I calculate the length of the linked list and normalize k using modulo. Then I use fast and slow pointers to find the new tail. I break the list after the new tail, take the next node as the new head, and connect the old tail to the original head."
 */

//package LinkedList;
//public class ListNode {
//     int val;
//     ListNode next;
//     ListNode() {}
//     ListNode(int val) { this.val = val; }
//     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
//}
//
//public class RotateList {
//    public int length(ListNode head){       // Step 1: Calculate the length of the linked list.
//        int len = 0;
//        ListNode temp = head;
//        while(temp != null){
//            temp = temp.next;
//            len++;
//        }
//        return len;
//    }
//    public ListNode rotateRight(ListNode head, int k) {
//        if(head == null || head.next == null) return head;      // Step 2: Handle edge cases. Empty list or single-node list cannot be rotated.     [Also, if(head == null || head.next == null || k == 0) in some case]
//
//        int n = length(head);           // Step 3: Find the length of the linked list.
//        k %= n;                         // Step 4: Remove unnecessary rotations. Example: n = 5, k = 7 => k = 2
//
//        if(k == 0) return head;         // If k becomes 0, original list remains unchanged.
//
//        ListNode slow = head;           // Step 5: Initialize slow and fast pointers.
//        ListNode fast = head;
//        for(int i=1;i<=k+1;i++){        // Step 6: Move fast pointer k+1 steps ahead. This maintains a gap of k+1 nodes between slow and fast.  //Why k+1 steps =>Hum fast ko k+1 steps aage isliye move karte hain taaki jab fast == null ho, tab slow new tail par ho.
//            fast = fast.next;           //**Important: for Left Rotation [i ek step kam tak chalega and i=0 se initialized hogi like for(int i=0;i<=k;i++)]
//        }
//        while(fast != null){            // Step 7: Find new tail =>Move both pointers together. When fast reaches null, slow reaches the new tail.
//            slow = slow.next;
//            fast = fast.next;
//        }
//
//        ListNode a = slow.next;         // Step 8: Store the new head. slow.next is the starting point of the last k nodes.
//        slow.next = null;               // Step 9: Break the original linked list into two parts.
//
//        // Step 10: Find the tail of the second part. [Means, Find old tail of second part]
//        ListNode tail = a;
//        while(tail.next != null){
//            tail = tail.next;
//        }
//        tail.next = head;               // Step 11: Connect the old head after the old tail.
//        return a;                       // Step 12: Return the new head.
//    }
//}
