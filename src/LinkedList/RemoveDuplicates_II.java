/*  Approach: Two-pointer approach      [TC: O(n), SC: O(1)]
# Main logic to remember:
- If current value is unique → add it to the result.
- If current value is duplicated → skip its entire group.
- Finally, terminate the result list.

# Remember these 4 important operations
t.next = i;         // Attach unique node to result
t = i;              // Move result pointer
i = j;              // Skip duplicate group
t.next = null;      // Terminate final result


# Complete logic in one flow

                                    Start: i != null
                                            ↓
                                Check: i.val == i.next.val?
                                            ↓
                             No – Unique            Yes – Duplicate
                             t.next = i             j = i.next
                             t = i                  Skip same values
                             i = i.next             i = j

                                            ↓
                                  Repeat until i == null

                                            ↓
                                      t.next = null
                                     Return dummy.next

 */
//Note: Agar mujhe ayesa lage in future head change ho jaye to uss condition me ek dummy node create karte hai, is known as farzi node.


//package LinkedList;
//public class ListNode {
//     int val;
//     ListNode next;
//     ListNode() {}
//     ListNode(int val) { this.val = val; }
//     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
//}
//
//public class RemoveDuplicates_II {
//    //Optimized code     [TC: O(n), SC: O(1)]
//    public ListNode deleteDuplicates(ListNode head) {
//        ListNode dummy = new ListNode(-1);              // Step 1: Create a dummy node to handle head deletion cases.
//        ListNode t = dummy;                                 // Step 2: 't' maintains the last node of the final result.
//        ListNode i = head;                                  // Step 3: 'i' traverses the original linked list.
//
//        while (i != null) {                                 // Step 4: Traverse until all nodes are processed.
//            if (i.next == null || i.val != i.next.val) {    // Step 5: Check whether the current node is unique. // Case 1: i is the last node. // Case 2: Current value is different from the next node.
//                t.next = i;                                 // Connect the unique node to the result list.
//                t = i;                                      // Move 't' to the newly added node.
//                i = i.next;                                 // Move 'i' to the next node.
//            } else {                                        // Step 6: Duplicate found.
//                ListNode j = i.next;                        // 'j' starts from the next node of 'i'.
//                while (j != null && j.val == i.val) {       // Step 7: Skip all nodes having the same value as 'i'.
//                    j = j.next;
//                }
//                i = j;                                      // Step 8: Move 'i' to the first different node. // All nodes of the duplicate group are skipped.
//            }
//        }
//        t.next = null;               //Important            // Step 9: Terminate the result list. // Prevent unwanted connections to skipped duplicate nodes.
//        return dummy.next;                                  // Step 10: Return the actual head (ignore dummy node).
//    }
//
//
//    //Less optimized
////    public ListNode deleteDuplicates(ListNode head) {
////        ListNode dummy = new ListNode(-1);
////        ListNode t = dummy;
////        ListNode i = head; // i will travel LL
////        while(i != null){
////            if(i.next==null || i.val != i.next.val){
////                t.next = i;
////                t = i;
////                i = i.next;
////            }
////            else{ // i.val == i.next.val
////                ListNode j = i.next;
////                while(j!=null && j.val == i.val){
////                    j = j.next;
////                }
////                i = j;
////            }
////        }
////        t.next = i;         //use t.next=null; instead of t.next=i;
////        return dummy.next;
////    }
//}


/* Why use t.next=null instead of t.next=i
Ans: t.next = i; mein khud koi problem nahi hai. Problem tab hoti hai jab duplicate nodes skip karne ke baad purana connection properly terminate nahi karte.

1. Problem kya thi?
Example:
1 -> 2 -> 3 -> 3 -> 4 -> 4 -> 5 -> null


Suppose t node 2 par hai aur i duplicate group 3 -> 3 ko skip karke 4 par pahunch gaya.

Duplicate nodes skip karne ke baad:
dummy -> 1 -> 2 -> 3 -> 3 -> 4 -> 4 -> 5
                  ^
                  t

i -> 4 -> 4 -> 5


Notice: Original linked list mein 2.next abhi bhi 3 ko point kar raha hai.
2. t.next = i kya karta hai?
t.next = i;


Ye 2.next ko directly 4 se connect kar deta hai.
dummy -> 1 -> 2 -> 4 -> 4 -> 5
                  ^
                  t


Isliye purana connection overwrite ho jata hai.
3. Phir t.next = null kyun?
Suppose input:
1 -> 2 -> 3 -> 3 -> null


Duplicate 3 skip karne ke baad:
dummy -> 1 -> 2 -> 3 -> 3 -> null
                  ^
                  t

i = null


Ab:
t.next = null;


Result:
1 -> 2 -> null


Ye final list ko explicitly terminate karta hai.
4. Dono statements ka difference
Statement	Purpose
t.next = i	Unique node ko result list se connect karna
t.next = null	Result list ko terminate karna

Important correction: Tumhare original code mein t.next = i end mein bhi logically correct tha, kyunki i unique node ya null hota hai. Maine cleaned-up version mein t.next = null use kiya, jo termination ko explicitly show karta hai.

Remember: t.next = i ko problem mat samajhna. Ye linked list mein connection update karne ka operation hai.
 */