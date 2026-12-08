//This is the best solution for all Left rotation (b/q no need to travel extra loop).   =>Ye v gfg par acceptable nhi hai
/* Note: The mistake was not in your left-rotation concept; it was in combining the pointer movement and loop conditions incorrectly.

# Key points of Left Rotation
    Approach	        Fast movement	    Second loop condition
    Approach 1	        k+1 steps	        fast != null
    Approach 2(gfg)	    k steps	            fast.next != null

# Remember this formula:
    Loop	                    Total iterations
    i = 0; i < k; i++	        k
    i = 1; i <= k; i++	        k
    i = 0; i <= k; i++	        k+1
*/

package LinkedList;

public class RotateList_Left_GFG {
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
        for(int i=0;i<k;i++){           //Important: for Left Rotation  //Step 6: Move fast pointer k steps ahead.
            fast = fast.next;
        }
        while(fast.next != null){       // Step 7: Find new tail =>Move both pointers together. When fast reaches null, slow reaches the new tail.
            slow = slow.next;
            fast = fast.next;
        }

        Node a = slow.next;             // Step 8: Store the new head. slow.next is the starting point of the last k nodes.
        slow.next = null;               // Step 9: Break the original linked list into two parts.
        fast.next = head;               // Step 10: Connect the old head after the old tail.
        return a;                       // Step 11: Return the new head.
    }
}


/* Dry run (Specially for gfg solution)
head = [10, 20, 30, 40, 50],    k = 4
Expected Output: 50 -> 10 -> 20 -> 30 -> 40


Step 1: Calculate length and normalize k
n = 5
k = 4 % 5 = 4

Step 2: Initialize pointers
        slow, fast
            |
            v
           10 -> 20 -> 30 -> 40 -> 50 -> null


Step 3: Move fast k steps ahead
        Iteration     fast
        ------------------
        Initial        10
        i = 0          20
        i = 1          30
        i = 2          40
        i = 3          50


After loop:
        slow
         |
         v
        10 -> 20 -> 30 -> 40 -> 50 -> null
                                 ^
                                 |
                                fast


Step 4: Move both pointers
while(fast.next != null) {
    slow = slow.next;
    fast = fast.next;
}

Here, fast.next == null already, so the loop executes 0 times.

Final positions:
        slow
         |
         v
        10 -> 20 -> 30 -> 40 -> 50 -> null
                                 ^
                                 |
                                fast


Step 5: Store new head
        newHead
           |
           v
          50 -> null


Step 6: Break the linked list
        Part 1:
        10 -> 20 -> 30 -> 40 -> null

        Part 2:
        50 -> null


Step 7: Connect old tail to old head
        newHead
           |
           v
          50 -> 10 -> 20 -> 30 -> 40 -> null


Step 8: Return
Expected Output Matched
50 -> 10 -> 20 -> 30 -> 40 -> null


Remember: slow finds the new tail, slow.next becomes the new head, and fast is already the old tail.
 */
