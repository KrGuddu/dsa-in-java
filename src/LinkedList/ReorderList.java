//Approach: 2-Pointers(Fast & Slow) + Reverse Second Half + Merge Alternately       [TC: O(n), SC: O(1)(Auxiliary Space)]
//Solution Tips: Find Middle → Split → Reverse Second Half → Alternate Merge
//Important: No value comparison required. Original nodes must be rearranged.


/* Question?
Given ll: L0 → L1 → … → Ln - 1 → Ln
Reorder the list to be on the following form: L0 → Ln → L1 → Ln - 1 → L2 → Ln - 2 → …

Meaning: Linked-list ko reorder karna hai iss form me:
First node → Last node → Second node → Second-last node → Third node → Third-last node → ...

Example 1:
Input: 1 → 2 → 3 → 4
Output: 1 → 4 → 2 → 3

Example 2:
Input: 1 → 2 → 3 → 4 → 5
Output: 1 → 5 → 2 → 4 → 3

Important: Is problem mein values ko sort nahi karna hai. Original nodes ka order rearrange karna hai.

# Correct approach: Fast & Slow Pointers + Reverse Second Half + Merge Alternately
1. Find Middle: Slow and Fast pointers.
2. Break List: Separate into two halves.
3. Reverse Second Half: Reverse the second half.
4. Merge Alternately: First half ka ek node, second half ka ek node connect karo, fir second half ka ek node remaining first half se connect karo, And so on.

# Complexity Analysis
    Operation	            TC
    Find Middle	            O(n)
    Reverse Second Half	    O(n/2)
    Merge Alternately	    O(n/2)
    Total	                O(n)

- Time Complexity: O(n)
- Auxiliary Space Complexity: O(1)
 */

package LinkedList;

public class ReorderList {
    static ListNode reverse(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;
        while (curr != null) {
            ListNode fwd = curr.next;   // Store next node
            curr.next = prev;           // Reverse link
            prev = curr;                // Move prev ahead
            curr = fwd;                 // Move curr ahead
        }
        return prev;                    // Return new head
    }
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) return;

        // Step 1: Find end of first half
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Split and reverse second half
        ListNode head2 = slow.next;     // Start of second half
        slow.next = null;               // Break the list
        head2 = reverse(head2);         // Reverse second half

        // Step 3: Merge both halves alternately
        ListNode t1 = head;
        ListNode t2 = head2;
        while (t2 != null) {
            ListNode fwd1 = t1.next;    // Save next of first half
            ListNode fwd2 = t2.next;    // Save next of second half

            t1.next = t2;               // Connect first node to second half
            t2.next = fwd1;             // Connect second node to remaining first half

            t1 = fwd1;                  // Move first pointer
            t2 = fwd2;                  // Move second pointer
        }
    }
}


/* Dry Run
Input: 1 → 2 → 3 → 4 → 5 → null

Step 1: Find middle
        1 → 2 → 3 → 4 → 5 → null
                S       F

Slow node 3 par hai.

Step 2: Break and reverse second half
First half: 1 → 2 → 3 → null
Second half: 4 → 5 → null
After reverse: Second half: 5 → 4 → null

Step 3: Merge alternately
Initially:
        First:  1 → 2 → 3 → null
                t1

        Second: 5 → 4 → null
                t2

First iteration:
        1 → 5 → 2 → 3 → null
            ↑
            t2

Second iteration:
        1 → 5 → 2 → 4 → 3 → null
                    ↑
                    t2

t2 == null, so loop terminate.
Output: 1 → 5 → 2 → 4 → 3
 */