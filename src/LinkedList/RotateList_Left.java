//This solution is good for left rotation but not perfect for gfg solution (b/q gfg having another condition & test cases). So it will give and Wrong answer for gfg.

package LinkedList;

public class RotateList_Left {
    public int length(Node head){       // Step 1: Calculate the length of the linked list.
        int len = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            len++;
        }
        return len;
    }
    public Node rotate(Node head, int k) {
        if(head == null || head.next == null) return head;      // Step 2: Handle edge cases. Empty list or single-node list cannot be rotated.

        int n = length(head);           // Step 3: Find the length of the linked list.
        k %= n;                         // Step 4: Remove unnecessary rotations. Example: n = 5, k = 7 => k = 2
        if(k == 0) return head;         // If k becomes 0, original list remains unchanged.

        Node slow = head;               // Step 5: Initialize slow and fast pointers.
        Node fast = head;
        for(int i=0;i<=k;i++){          //Important: for Left Rotation  //Step 6: Move fast pointer k steps ahead.
            fast = fast.next;
        }
        while(fast != null){            // Step 7: Find new tail =>Move both pointers together. When fast reaches null, slow reaches the new tail.
            slow = slow.next;
            fast = fast.next;
        }

        Node a = slow.next;             // Step 8: Store the new head. slow.next is the starting point of the last k nodes.
        slow.next = null;               // Step 9: Break the original linked list into two parts.

        // Step 10: Find the tail of the second part. [Means, Find old tail of second part]
        Node tail = a;
        while(tail.next != null){
            tail = tail.next;
        }
        tail.next = head;               // Step 11: Connect the old head after the old tail.
        return a;                       // Step 12: Return the new head.
    }
}
