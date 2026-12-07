/* Approach: Fast & Slow Pointers   [Length + Fast & Slow Pointers + Link Reconnection]    [TC: O(n), SC: O(1)]

# Linked-List Rotation:
    - For Right Rotation: n-k nodes ke baad break karo.
    - For Left Rotation: k nodes ke baad break karo.
    - Dono mein old tail ko old head se connect karo.

# Ek important trick – Right aur Left ka relation
Same linked list ke liye:
             Left Rotation(k) = Right Rotation}(n-k)
        Aur: Right Rotation(k) = Left Rotation(n-k)

Example: n = 5, k = 2
- Right rotate by 2 = Left rotate by 3.
- Left rotate by 2 = Right rotate by 3.


Interview mein main logic:
"First, I calculate the length of the linked list and normalize k using modulo. Then I use fast and slow pointers to find the new tail. I break the list after the new tail, take the next node as the new head, and connect the old tail to the original head."

# Code logic
Tumhara solution 5 steps mein kaam karta hai:
1. Edge cases handle karo.
2. Linked list ki length calculate karo.
3. k %= n se unnecessary rotations remove karo.
4. Slow aur fast pointers se new tail find karo.
5. List ko break karke reconnect karo.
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
//        if(head == null || head.next == null) return head;      // Step 2: Handle edge cases. Empty list or single-node list cannot be rotated.
//
//        int n = length(head);           // Step 3: Find the length of the linked list.
//        k %= n;                         // Step 4: Remove unnecessary rotations. Example: n = 5, k = 7 => k = 2
//
//        if(k == 0) return head;         // If k becomes 0, original list remains unchanged.
//
//        ListNode slow = head;           // Step 5: Initialize slow and fast pointers.
//        ListNode fast = head;
//        for(int i=1;i<=k+1;i++){        // Step 6: Move fast pointer k+1 steps ahead. This maintains a gap of k+1 nodes between slow and fast.  //Why k+1 steps =>Hum fast ko k+1 steps aage isliye move karte hain taaki jab fast == null ho, tab slow new tail par ho.
//            fast = fast.next;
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
