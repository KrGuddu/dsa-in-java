//Approach 2: Two Pointers (Without Length Calculation)     [TC: O(n + m), SC: O(1)]   =>Interview recommendation
/* Note: No length, No extra loop, short code, same TC & SC.    =>Unequal length aur no-intersection cases automatically handle hote hain.

   Main Logic:
   - Two pointers temp1 and temp2 banao.
   - Dono ko respective heads se start karo.
   - Jab pointer null ho jaaye, use doosri Linked List ke head par bhej do.
   - Jab dono pointers same node par aa jaayein, wahi intersection hai.

   Note: temp1 == null ? head2 : temp1.next ka matlab hai: agar pointer list ke end par pahunch gaya toh doosri list ke head par bhejo, otherwise next node par move karo.
*/

package LinkedList;

public class Intersection_Of_Two_LL_WithoutLength {
    public ListNode getIntersectionNode(ListNode head1, ListNode head2) {
        ListNode temp1 = head1;
        ListNode temp2 = head2;

        while (temp1 != temp2) {
            temp1 = (temp1 == null) ? head2 : temp1.next;   //agar temp1 null ho jaye to temp1 ko head2 par bhej do otherwise temp1 ko ek step badha do.
            temp2 = (temp2 == null) ? head1 : temp2.next;   //agar temp2 null ho jaye to temp2 ko head1 par bhej do otherwise temp2 ko ek step badha do.
        }
        return temp1;
    }
}


/* Dry Run
Step 1: Initial Linked Lists: Same example use karte hain
List A:
        head1
          |
          v
        +---+    +---+    +---+    +---+    +----+
        | 1 | -> | 2 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +----+
                            ^
                            |
                          COMMON

List B:
        head2
          |
          v
        +---+    +---+    +---+    +---+    +---+    +----+
        | 3 | -> | 4 | -> | 5 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +---+    +----+

Length A = 5
Length B = 6


Step 2: Initialize both pointers
ListNode temp1 = head1;
ListNode temp2 = head2;

A:  temp1
       |
       v
    1 → 2 → 8 → 9 → 10 → NULL

B:  temp2
       |
       v
    3 → 4 → 5 → 8 → 9 → 10 → NULL


Step 3: While loop — dry run
Pointer movement table:
            Iteration	temp1	        temp2
            Initial	    1	            3
            1	        2	            4
            2	        8	            5
            3	        9	            8
            4	        10	            9
            5	        NULL	        10
            6	        3 (head2)	    NULL
            7	        4	            1 (head1)
            8	        5	            2
            9	        8	            8

Intersection Found

Step 4: Visualize the pointer switching
temp1 traversal:
            List A:
            1 → 2 → 8 → 9 → 10 → NULL
                                     |
                                     v
            List B:
            3 → 4 → 5 → 8 → 9 → 10 → NULL

temp2 traversal:
            List B:
            3 → 4 → 5 → 8 → 9 → 10 → NULL
                                     |
                                     v
            List A:
            1 → 2 → 8 → 9 → 10 → NULL

Why does this work?
Dono pointers total equal distance travel karte hain:
- temp1: List A + List B
- temp2: List B + List A
Isliye dono ko intersection tak pahunchne ke liye equal distance milta hai.

Step 5: Return intersection node
return temp1;

temp1                 temp2
  |                     |
  v                     v
  8  →  9  →  10  → NULL

Answer = Node(8).


# Approach comparison
        Property	             Approach 1	    Approach 2
        Length calculation	        Yes	            No
        Extra loops	                Yes	            No
        Two pointers	            Yes	            Yes
        TC	                        O(n + m)	    O(n + m)
        SC	                        O(1)	        O(1)
        Code	                    Longer	        Shorter


Important: No intersection case
Agar intersection nahi hai, toh dono pointers eventually null par aa jayenge.
while (temp1 != temp2)

Condition false ho jayegi because null == null.

And:
return temp1; // null

 */