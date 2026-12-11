/* Que: Find the sum of every pair of twin nodes (first + last, second + second-last, etc.) and return the maximum sum.
# Question kya keh raha hai?
- Linked List ki length always even hogi.
- First node ka twin last node hoga.
- Second node ka twin second-last node hoga.
- Third node ka twin third-last node hoga.
- Isi tarah pairs bante jayenge.


# Simple formula:
Agar Linked List mein n nodes hain, toh:
- First pair: 0 + (n-1)
- Second pair: 1 + (n-2)
- Third pair: 2 + (n-3)
Yahan + ka matlab node values ka sum hai, index ka addition nahi.

Ex:
Input: 5 → 4 → 2 → 1 → null

Actually nodes ke index aur values:
Index:   0   1   2   3
Value:   5   4   2   1

Twin pair sums:
Pair 1 = 5 + 1 = 6
Pair 2 = 4 + 2 = 6

So, Maximum twin sum: Maximum(6, 6) = 6

Note: LC 234: Palindrome Linked List    => Dono halves ke corresponding nodes equal hain ya nahi?
      LC 2130: Maximum Twin Sum	        => Dono halves ke corresponding nodes ka sum calculate karke maximum find karna hai.


# Solution Approach: Fast & Slow Pointers + Reverse Second Half + Two Pointer Comparison
1. Find Middle: Use slow and fast pointers to find the middle of the linked list.
2. Reverse Second Half: Reverse the second half of the linked list.
3. Calculate Twin Sum: Use two pointers to traverse both halves and calculate i.val + j.val.
4. Find Maximum: Update the maximum twin sum using Math.max().
5. Return the maximum sum.
 */


/* Dono mein kya difference hai:
- 1st Approach: slow se lekar last node tak poori remaining list reverse karta hai.
- 2nd Approach: slow.next se second half ko separate karta hai, reverse karta hai aur finally original linked list restore karta hai.
Noote: Sabse important difference hai ki 1st Approach original linked list ko modify kar deta hai, jabki 2nd Approach original linked list ko restore kar deta hai.


# Dono codes mein main difference
Point	                        1st Approach                            2nd Approach
Middle finding	                Slow & Fast	                            Slow & Fast
Approach	                    Reverse from middle	                    Break + Reverse + Restore
Reverse starting point	        slow	                                slow.next
First half separate	            No	                                    Yes
Second half reverse	            No, middle se last tak reverse	        Yes, middle ke baad wala part
Comparison	                    Both pointers	                        Both pointers
Extra breaking required	        No	                                    Yes
Original list	                Modified	                            Restored
TC	                            O(n)	                                O(n)
SC	                            O(1)	                                O(1)


Meri recommendation: Dono approaches samjho. Lekin 2nd approach ko prefer karo agar original linked list ko preserve karna important hai.


Summary?
Approach 1: Fast & Slow + Reverse from Middle
Original LL: Modified
TC: O(n)
SC: O(1)

Approach 2: Fast & Slow + Break + Reverse + Compare + Restore
Original LL: Preserved/Restored
TC: O(n)
SC: O(1)

Important learning: Slow-fast loop ki condition change hone se slow pointer ki final position change hoti hai. Linked List problems mein ye bahut important concept hai.
 */


package LinkedList;

//2nd Approach: 2-Pointers(Fast & Slow) + Reverse Second Half + Two Pointer Comparison     [TC:O(n), SC:O(1)]       =>The Best
//Solution Tips: 2-Pointers(Fast & Slow) + Break + Reverse Second Half + Twin Sum + Restore
public class MaximumTwinSumOfLL {
    static ListNode reverse(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;
        ListNode fwd = null;

        while (curr != null) {
            fwd = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fwd;
        }
        return prev;
    }
    public int pairSum(ListNode head) {
        // Step 1: Find middle
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Break and reverse second half
        ListNode head2 = slow.next;
        slow.next = null;
        head2 = reverse(head2);

        // Step 3: Calculate maximum twin sum
        ListNode i = head;
        ListNode j = head2;
        int maxSum = 0;

        while (j != null) {
            int sum = i.val + j.val;
            maxSum = Math.max(maxSum, sum);
            i = i.next;
            j = j.next;
        }

        // Step 4: Restore original linked list
        head2 = reverse(head2);
        slow.next = head2;
        return maxSum;
    }
}



//1st Approach: 2-Pointers(Fast & Slow) + Reverse Second Half + Two Pointer Comparison     [TC:O(n), SC:O(1)]   =>This code run on leetcode
//Solution Tips: 2-Pointers(Fast & Slow) + Reverse from Middle + Compare Twin Sum
//public class MaximumTwinSumOfLL {
//    static ListNode reverse(ListNode head) {
//        ListNode curr = head;
//        ListNode prev = null;
//
//        while (curr != null) {
//            ListNode fwd = curr.next;
//            curr.next = prev;
//            prev = curr;
//            curr = fwd;
//        }
//        return prev;
//    }
//    public int pairSum(ListNode head) {
//        // Step 1: Find middle
//        ListNode slow = head;
//        ListNode fast = head;
//
//        while (fast != null && fast.next != null) {
//            slow = slow.next;
//            fast = fast.next.next;
//        }
//
//        // Step 2: Reverse second half
//        ListNode head2 = reverse(slow);
//
//        // Step 3: Calculate maximum twin sum
//        ListNode i = head;
//        ListNode j = head2;
//        int maxSum = 0;
//
//        while (j != null) {
//            int sum = i.val + j.val;
//            maxSum = Math.max(maxSum, sum);
//            i = i.next;
//            j = j.next;
//        }
//        return maxSum;
//    }
//}
