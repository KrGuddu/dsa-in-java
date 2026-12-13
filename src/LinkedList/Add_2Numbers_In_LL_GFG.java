/* Que: Add Numbers Represented by Two Linked Lists                    [Sir]
   Approach: Reverse Both Lists + Dummy Node + Carry Propagation       [TC: O(n+m), AS: O(1)]

## Code logic
Suppose:
    List 1: 1 -> 2 -> 3
    List 2: 9 -> 9 -> 9
    These represent: 123 + 999 = 1122

Step 1. Reverse both linked lists
    List 1: 3 -> 2 -> 1
    List 2: 9 -> 9 -> 9
    - Ab addition least significant digit se start hogi.

Step 2. Create dummy node
    Node dummy = new Node(-1);          //dummy: result linked list ka starting point hai.
    Node temp = dummy;                  //temp: result list mein new nodes attach karega.

Step 3. Initialize carry = 0
Dono lists ke current digits aur carry ko add karenge.
    sum = carry + t1.data + t2.data;
    digit = sum % 10;
    carry = sum / 10;

Step 4. Create result node: Har iteration mein calculated digit ka new node banayenge.
Step 5. Handle remaining carry: Agar carry bacha hai, toh uska node bhi add karenge.
Step 6. Reverse result list: Result ko original forward order mein laane ke liye.


## Dry run
Input:
List 1: 1 -> 2 -> 3
List 2: 9 -> 9 -> 9


After reverse:
List 1: 3 -> 2 -> 1
List 2: 9 -> 9 -> 9


Initial:
carry = 0
dummy -> null
temp = dummy


DIGIT-BY-DIGIT EXECUTION
Iteration	    t1	    t2	    Sum	    Digit	    Carry
1	            3	    9	    12	    2	        1
2	            2	    9	    12	    2	        1
3	            1	    9	    11	    1	        1


Result list (reverse order):
    dummy
      |
      v
    -1 -> 2 -> 2 -> 1

    Carry = 1 remains.


Append new node: -1 -> 2 -> 2 -> 1 -> 1
Reverse result: 1 -> 1 -> 2 -> 2 -> null
Output: 1122


## Complexity
Let n and m be the lengths of the two lists.
- Time: O(n + m)
- Auxiliary Space: O(1) excluding the output list.

Important: This version creates a separate result list. The result nodes require O(max(n,m)) space. It does not modify the input lists back to their original order. The input lists have been reversed.
 */


package LinkedList;

public class Add_2Numbers_In_LL_GFG {
    static Node reverse(Node head) {    // Reverse linked list
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node fwd = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fwd;
        }
        return prev;
    }

    public Node addTwoLists(Node head1, Node head2) {
        // Step 1: Reverse both input lists
        head1 = reverse(head1);
        head2 = reverse(head2);

        // Step 2: Create dummy node
        Node dummy = new Node(-1);
        Node temp = dummy;

        int carry = 0;

        // Step 3: Add corresponding digits
        while (head1 != null || head2 != null) {
            int sum = carry;
            if (head1 != null) {
                sum += head1.data;
                head1 = head1.next;
            }
            if (head2 != null) {
                sum += head2.data;
                head2 = head2.next;
            }

            // Calculate digit and carry
            carry = sum / 10;
            int digit = sum % 10;

            // Attach new node to result
            temp.next = new Node(digit);
            temp = temp.next;
        }

        // Step 4: Add remaining carry
        if (carry > 0) {
            temp.next = new Node(carry);
        }

        // Step 5: Reverse result
        Node result = reverse(dummy.next);

        // Step 6: Remove leading zeros
        while (result != null && result.data == 0 && result.next != null) {
            result = result.next;
        }

        return result;
    }
}
