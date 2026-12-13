/* Que: Add Two Numbers     [Approach: Direct Iterative Addition + Dummy Node + Carry Propagation]        [TC: O(max(m, n)), AS: O(1), Output Space: O(max(m, n) + 1)]
- Yahan reverse karne ki zaroorat nahi hai.

# Why?
Because LeetCode already gives digits in reverse order.

# Understand the input
l1 = 2 -> 4 -> 3
l2 = 5 -> 6 -> 4

# Important:
These lists represent: 342 + 465 = 807
Digits reverse order mein stored hain.

Isliye first node hi ones digit hai.
    342
  + 465
  -----
    807


## Code logic
Step 1. Create dummy node
        ListNode dummy = new ListNode(-1);      //dummy: Result list ka starting point.
        ListNode temp = dummy;                  //temp: Result list mein nodes attach karega.

Step 2. Initialize carry = 0
Step 3. Traverse both lists
        Loop tab tak chalega jab tak:
        - l1 != null, OR
        - l2 != null, OR
        - carry != 0
        So, while (l1 != null || l2 != null || carry != 0)

Step 4. Calculate sum: Agar kisi list mein node available nahi hai, toh uski digit 0 consider karenge.
Step 5. Calculate digit and carry
        int digit = sum % 10;
        carry = sum / 10;

Step 6. Create and attach new node
        temp.next = new ListNode(digit);
        temp = temp.next;

Step 7. Return result
        return dummy.next;

## Dry run
    Input:
    l1 = 2 -> 4 -> 3
    l2 = 5 -> 6 -> 4


Initial:
    carry = 0
    dummy -> null
    temp = dummy


DIGIT-BY-DIGIT EXECUTION
Iteration	l1	    l2	    Sum	    Digit	Carry
1	        2	    5	    7	    7	    0
2	        4	    6	    10	    0	    1
3	        3	    4	    8	    8	    0


Iteration 1
    sum = 0 + 2 + 5 = 7

    digit = 7 % 10 = 7
    carry = 7 / 10 = 0

    dummy -> 7


Iteration 2
    sum = 0 + 4 + 6 = 10

    digit = 10 % 10 = 0
    carry = 10 / 10 = 1

    dummy -> 7 -> 0


Iteration 3
    sum = 1 + 3 + 4 = 8

    digit = 8 % 10 = 8
    carry = 8 / 10 = 0

    dummy -> 7 -> 0 -> 8


Final: 7 -> 0 -> 8 -> null
Output: 807

## Important edge case: Final carry
Input:
l1 = 9 -> 9 -> 9
l2 = 1


Dry run:
Iteration	l1	    l2	    Sum	    Digit	Carry
1	        9	    1	    10	    0	    1
2	        9	    0	    10	    0	    1
3	        9	    0	    10	    0	    1
4	        0	    0	    1	    1	    0

Result: 0 -> 0 -> 0 -> 1 -> null
This represents 1000.

# Why is carry != 0 included in the while condition?
Agar hum sirf dono lists ke non-null hone par loop chalate, toh last remaining carry process nahi hota.


## Complexity
Let m and n be lengths of the two lists.
- Time: O(max(m, n))
- Auxiliary Space: O(1) excluding output list.
- Output Space: O(max(m, n) + 1)
 */

package LinkedList;

public class Add_2Numbers_In_LL_LC2 {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // Dummy node for result list
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {    // Continue while either list or carry exists
            int sum = carry;
            if (l1 != null) {       // Add digit from first list
                sum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {       // Add digit from second list
                sum += l2.val;
                l2 = l2.next;
            }

            // Calculate digit and carry
            int digit = sum % 10;
            carry = sum / 10;

            // Create and attach result node
            temp.next = new ListNode(digit);
            temp = temp.next;
        }
        return dummy.next;          // Return actual result, skipping dummy
    }
}
