/* 2nd Method: Approach: Two Pointers (Slow & Fast)
Que: Check is Palindrome or not
And: 1st half = Reverse of 2nd half

So, Code logic
1. Break the list in two parts
2. Reverse the 2nd part of list
3. Compare both list [if 1st part of all nodes is equal to 2nd part of all nodes then it is palindrome linked list, otherwise not palindrome]

In Detail (3 steps)
Step 1: Find middle and break the list  =>Use slow and fast pointers to reach the middle, then separate the list into two halves.
Step 2: Reverse the second half =>Reverse the second half so that both lists can be compared from their starting nodes.
Step 3: Compare both halves =>Compare node values one by one. If any value differs, return false; otherwise return true.

# Complexity analysis
Operation	            Time Complexity
Find middle	            O(n)
Break list	            O(1)
Reverse second half	    O(n/2)
Compare both halves	    O(n/2)
Total	                O(n)

- Time Complexity: O(n)
- Auxiliary Space Complexity: O(1)
You are modifying the original linked list, but not creating any additional data structure.


Note: Currently, you reverse the second half and leave the original linked list modified.
So, If i want to preserve the original list, reverse the second half again after comparison.
Also, instead of returning false immediately inside the comparison loop, store the result and restore the list before returning.
 */


/* 1st Method: ArrayList + Two Pointers     [TC: O(n), SC: O(n)]
Steps:
1. Traverse the linked list and store all node values in an ArrayList.
2. Initialize two pointers:
   - i = 0 (start)
   - j = arr.size() - 1 (end)
3. Compare arr[i] and arr[j].
4. If values differ, return false.
5. Otherwise, increment i and decrement j until i > j.
6. If all values match, return true.
 */

package LinkedList;
//class Node {
//    int data;
//    Node next;
//
//    Node(int d) {
//        data = d;
//        next = null;
//    }
//}

public class isPalindrome_InLL {
    //2nd method: Approach: Two Pointers (Slow & Fast) + Reverse Second Half + Comparison   [TC:O(n), SC: O(1)]
    //Reverse the 2nd part of list
    static Node reverse(Node head) {
        Node curr = head;
        Node prev = null;
        Node fwd = null;
        while(curr != null){
            fwd = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fwd;
        }
        return prev;
    }
    public boolean isPalindrome(Node head){
        //Step1: Break the list
        Node slow = head;
        Node fast = head;
        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;                  //jab fast null par pahuchega to slow middle half tak pahuchega
        }
        Node head2 = slow.next;                     //Store 2nd part of list
        slow.next = null;                           //Then, break the original list in two parts
        head2 = reverse(head2);                     //Step2: Reverse 2nd part of list

        //Step3: Compare both list      [i initialized on head of the 1st list, and j on 2nd list]
        Node i = head;
        Node j = head2;
        while(j!=null){
            if(i.data != j.data) return false;      //if value of i and j is equal then it is a palindrome ll otherwise not palindrome
            i = i.next;
            j = j.next;
        }
        return true;

        //Also we write
//        while(j!=null){
//            if(i.data == j.data) return true;      //if value of i and j is equal then it is a palindrome ll otherwise not palindrome
//            i = i.next;
//            j = j.next;
//        }
//        return false;
    }


    //1st method: Approach: ArrayList + Two Pointers    [TC: O(n), SC: O(n)]
    //Approach: Convert Linked List to ArrayList + Two Pointer Comparison.
    // public boolean isPalindrome(Node head) {
    //     Node temp = head;
    //     ArrayList<Integer> arr = new ArrayList<>();
    //     while(temp!=null){
    //         arr.add(temp.data);
    //         temp = temp.next;
    //     }
    //     int i = 0, j = arr.size()-1;
    //     while(i<=j){
    //         int a = arr.get(i), b = arr.get(j);
    //         if(a!=b) return false;
    //         i++;
    //         j--;
    //     }
    //     return true;
    // }
}

