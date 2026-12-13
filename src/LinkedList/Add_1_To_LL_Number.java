/* Comparison   [Linked List: Addition of Numbers –  [Add_1_To_LL_Number,    Add_2Numbers_In_LL_GFG,     Add_2Numbers_In_LL_LC2]]
- Teeno problems ek hi concept par based hain: Digit-by-Digit Addition + Carry Propagation.

Lekin inmein ek important difference hai: digits kis direction mein stored hain.
1. GFG – Add 1 to a Number
One Linked List: 1 -> 2 -> 9 -> 9
Add 1 → 1 -> 3 -> 0 -> 0


2. GFG – Add Numbers Represented by Two Linked Lists    [Two Linked Lists · Forward Order]      =>Sir
1 -> 2 -> 3
9 -> 9 -> 9
Sum → 1 -> 1 -> 2 -> 2


3. LC.2 – Add Two Numbers     [Two Linked Lists · Reverse Order]
2 -> 4 -> 3
5 -> 6 -> 4
Sum → 7 -> 0 -> 8

# First: Understand the common formula
Har digit addition mein ye formula use hota hai:
    sum = carry + digit1 + digit2
    digit = sum \% 10
    carry = sum / 10


Java mein sum/10 integer division hota hai.
Example:
      9
    + 9
    ----
     18

- New digit = 18 % 10 = 8
- Carry = 18 / 10 = 1
Ab next position par carry add hoga.

## Compare all three approaches
    Feature	                GFG Add 1	    GFG Add 2Num	    LeetCode 2
    Input lists	            1	            2	                2
    Initial carry	        1	            0	                0
    Reverse input	        Yes	            Both	            No
    Dummy node	            No	            Yes	                Yes
    New result list	        No	            Yes	                Yes
    Final reverse	        Yes	            Yes	                No
    Carry propagation	    Yes	            Yes	                Yes


## Three approaches – Visual comparison
Problem 1: Add 1
1. Reverse original list.
2. Initialize carry = 1.
3. Update existing node values.
4. Append node if carry remains.
5. Reverse again.

Problem 2: Add Two Lists (Forward Order)
1. Reverse both input lists.
2. Create dummy node and initialize carry = 0.
3. Add corresponding digits.
4. Create result nodes and propagate carry.
5. Reverse result and remove leading zeros.

Problem 3: LeetCode 2 (Reverse Order)
1. Create dummy node and initialize carry = 0.
2. Traverse both lists directly.
3. Add corresponding digits.
4. Create result nodes and propagate carry.
5. Return dummy.next directly.


## What should you remember for interviews?
Three important concepts:
1. Reverse Linked List: Jab addition right-to-left karni ho aur digits forward order mein stored hon.
2. Dummy Node: Jab new result linked list construct karni ho.
3. Carry Propagation: Jab sum 10 ya usse zyada ho.

## Recommended practice order
    Order	Problem	                Main learning
    1	    GFG Add 1	            Basic carry propagation
    2	    LeetCode 2	            Two-list addition
    3	    GFG Add Two Lists	    Reversal + two-list addition

My recommendation: Teeno problems ke code ko alag-alag memorize mat karna. Common addition logic samjho. Bas identify karo ki input already reverse order mein hai ya tumhe reverse karna padega.
 */


/* Que: Add 1 to a Number Represented as Linked List
   Approach: Iterative Reversal + Carry Propagation        [TC: O(n), AS: O(1)]

## Code logic
    Suppose input hai: 1 -> 2 -> 9 -> 9 -> null
    Humein 1299 + 1 karna hai.

Step 1. Reverse the linked list    [Addition hamesha rightmost digit se start hota hai. Lekin linked list mein rightmost digit last node par hai.]
Isliye reverse karenge:
    Original: 1 -> 2 -> 9 -> 9
    Reversed: 9 -> 9 -> 2 -> 1

Step 2. Initialize carry = 1        [Kyunki humein number mein 1 add karna hai.]

Step 3. Traverse and update digits
Har node par:
    sum = curr.data + carry;
    curr.data = sum % 10;
    carry = sum / 10;

Step 4. Handle remaining carry      [Agar last node process karne ke baad bhi carry bacha hai, toh new node create karenge.]
Step 5. Reverse again  [Original digit order restore karne ke liye.]


## Dry run
Input: 1 -> 2 -> 9 -> 9
After reverse: 9 -> 9 -> 2 -> 1

Initial:
carry = 1

# DIGIT-BY-DIGIT EXECUTION
Iteration	    curr.data	    Sum	                New digit	    Carry
1	            9	            9 + 1 = 10	        0	            1
2	            9	            9 + 1 = 10	        0	            1
3	            2	            2 + 1 = 3	        3	            0
4	            1	            1 + 0 = 1	        1	            0

After processing: 0 -> 0 -> 3 -> 1
Reverse again: 1 -> 3 -> 0 -> 0 -> null
Output: 1300

# Special case: All digits are 9
Input:  9 -> 9 -> 9
After reverse and addition: 0 -> 0 -> 0
Carry remains 1, so append a new node: 0 -> 0 -> 0 -> 1
Reverse: 1 -> 0 -> 0 -> 0
 */

//package LinkedList;
//
//public class Add_1_To_LL_Number {
//    static Node reverse(Node head) {            //Reverse linked list iteratively
//        Node prev = null;
//        Node curr = head;
//
//        while (curr != null) {
//            Node fwd = curr.next;               // Save next node
//            curr.next = prev;                   // Reverse link
//            prev = curr;                        // Move prev
//            curr = fwd;                         // Move curr
//        }
//        return prev;                            // New head
//    }
//
//    public Node addOne(Node head) {
//        head = reverse(head);                   //Step 1: Reverse the list
//
//        Node curr = head;
//        Node last = null;
//        int carry = 1;                          // Add 1
//
//        while (curr != null && carry > 0) {     //Step 2: Propagate carry
//            int sum = curr.data + carry;
//            curr.data = sum % 10;               // Update digit
//            carry = sum / 10;                   // Update carry
//
//            last = curr;
//            curr = curr.next;
//        }
//        if (carry > 0) {                        //Step 3: Add new node if carry remains
//            last.next = new Node(carry);
//        }
//        return reverse(head);                   //Step 4: Restore original order
//    }
//}
