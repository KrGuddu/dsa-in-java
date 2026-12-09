/* Approach: Divide and Conquer (Merge Sort)
1. Approach: Divide and Conquer
    It works in three main steps:
    1. Divide: Find the middle node using Slow & Fast pointers and split the linked list into two halves.
    2. Conquer: Recursively apply Merge Sort to both halves until each list contains only one node.
    3. Combine: Merge both sorted halves into one sorted linked list using the two-pointer technique.

2. Visual representation
Example: 4 → 2 → 1 → 3 → null

    Step 1: Divide
           4 → 2 → 1 → 3
                 |
           -------------
           |           |
        4 → 2       1 → 3
         |             |
       -------       -------
       |     |       |     |
       4     2       1     3


    Step 2: Conquer: Each individual node is already sorted.

    Step 3: Combine (Merge)
        4       2       1       3
         \     /         \     /
          2 → 4           1 → 3
              \           /
               1 → 2 → 3 → 4


3. Approach summary
    Step	Technique	                Purpose
    1	    Slow & Fast pointers	    Find middle
    2	    Linked List splitting	    Divide into halves
    3	    Recursion	                Sort both halves
    4	    Two-pointer merging	        Merge sorted halves

4. Complexity
- Time: O(n log n)
- Auxiliary Space: O(log n)
- Approach: Divide and Conquer
- Sorting Algorithm: Merge Sort
- Stability: Stable sorting (because you use <= while merging).

# For your DSA notes:
    Merge Sort (Linked List)
        |
        +-- Approach: Divide and Conquer
        |
        +-- Divide: Slow & Fast pointers
        |
        +-- Conquer: Recursion
        |
        +-- Combine: Merge Two Sorted Lists
        |
        +-- TC: O(n log n)
        |
        +-- SC: O(log n)

 */

/* Solution logic
1. Break the list
    1. initialized 2-pointer(slow & fast) on head
    2. run the loop until fast.next and fast.next.next not reach at null and move slow 1-step and fast 2-step ahead
    3. Break the list
        1. slow ki next ko head mano
        2. slow ko null se connect karo
    4. Run this above these step using recursion and store/update both head
    5. Return merged list
2. Merge the list
    1. Sabse pahle i ko head1 and j ko head2 par rakho
    2. Ek dummy node banao and k ko dummy par rakh do (k==dummy)
    3. jab tak i and j dono null tak nhi pahuch jata tabtak loop chalao
        1. Check karo agar i ki value j ki value se chhoti and equal hai to
            1. k ko i se connect karo
            2. i ko ek step aage le jao
            3. i ko ek step age le jao
        2. OtherWise,
            1. k ko j se connect karo
            2. j ko ek step aage le jao
            3. k ko v ek step aage le jao
    4. Check karo agar i null par pahuch gya(ya i empty node hai) tab sirf k ko j se connect kar do, Otherwise i se connect karo
    5. dummy ki next return kar do
 */


/* TC: O(n log n), AS: O(log n)
Explanation:
1. Time Complexity: O(n log n)
   - Your algorithm has two main operations:
    1. Divide the linked list into two halves.
    2. Merge two sorted linked lists.

A. Divide operation — O(log n) levels
Every recursive call divides the linked list into two halves.

For example, if n = 8:
Level 0:          8
                 / \
Level 1:        4   4
               / \ / \
Level 2:       2  2 2  2
              / \/ \/ \/ \
Level 3:      1  1 1 1 1 1 1 1


Number of levels: log(8) = 3

Therefore, the recursion tree has O(log n) levels.

B. Merge operation — O(n) per level
Your merge() method:
while(i != null && j != null) {
    if(i.data <= j.data) {
        k.next = i;
        i = i.next;
    } else {
        k.next = j;
        j = j.next;
    }
    k = k.next;
}


Each node is visited and processed at most once during a merge level.

For n = 8:
            Level	        Total nodes processed
            Level 1	        8
            Level 2	        8
            Level 3	        8

Total work: n log_2 (n)
            O(n log n)

2. Space Complexity: O(log n)
    Your implementation uses:
    - slow, fast, head2 pointers.
    - i, j, k, dummy pointers.
    - Recursive function calls.
The important point is that you are not creating new linked-list nodes for dividing or merging. You are rearranging existing nodes.
However, every recursive call occupies stack memory.

For example, when n = 8, maximum recursion depth is approximately:
mergeSort(8)
    |
    +-- mergeSort(4)
            |
            +-- mergeSort(2)
                    |
                    +-- mergeSort(1)


Maximum recursion depth = O(log n).

Therefore: O(log n)

Auxiliary space is O(log n), excluding the original linked list.

3. Final Complexity Table
    Operation	                    Time Complexity	    Space Complexity
    Find middle (slow, fast)	    O(n) per level	    O(1)
    Divide using recursion	        O(log n) levels	    O(log n) stack
    Merge two sorted lists	        O(n) per level	    O(1)
    Overall	                        O(n log n)	        O(log n)

4. Important Interview Point
There are two common approaches to Merge Sort:
    Implementation	                        Time	        Auxiliary Space
    Array Merge Sort (recursive)	        O(n log n)	    O(n)
    Linked List Merge Sort (your code)	    O(n log n)	    O(log n)
    Linked List Merge Sort (iterative)	    O(n log n)	    O(1)

Why is linked-list merge sort space-efficient?

Because:
1. It does not require an additional array.
2. It reuses existing linked-list nodes.
3. It only requires O(log n) recursion stack space.

One correction in your code: Your base case should ideally be:
if (head == null || head.next == null) return head;


This handles both an empty list and a single-node list.

Interview answer: Merge Sort on a linked list takes O(n log n) time and O(log n) auxiliary space in a recursive implementation.
 */

package LinkedList;

//class Node {
//    int data;
//    Node next;
//    Node(int key) {
//        data = key;
//        next = null;
//    }
//}

//public class Merge_Sort_for_LinkedList {
//    public Node mergeSort(Node head) {
//        if(head.next == null) return head;      //Base case
//
//        Node slow = head;
//        Node fast = head;
//        while(fast.next != null && fast.next.next != null){     //for odd: fast.next != null     //for even: fast.next.next != null
//            slow = slow.next;
//            fast = fast.next.next;
//        }
//        Node head2 = slow.next;
//        slow.next = null;
//
//        head = mergeSort(head);                 //Recursion/magic apply here    //here, This class return type is Node so need to store in Node like head.
//        head2 = mergeSort(head2);               //∵ merge sort lagaya hai and merge sort me bar-bar list adha hota jayega and end me sort hokar ek sorted linked-list de isliye mergeSort(head) and mergeSort(head2) ko call kiya ye process dono node me hoge, so head and head2 pass kiya.
//        return merge(head, head2);
//
//    }
//
//    Node merge(Node head1, Node head2) {        //This method is "Merge_Two_Sorted_Lists" question
//        Node i = head1;
//        Node j = head2;
//        Node dummy = new Node(-1);
//        Node k = dummy;
//
//        while(i != null && j != null){
//            if(i.data <= j.data){
//                k.next = i;
//                i = i.next;
//            }
//            else{
//                k.next = j;
//                j = j.next;
//            }
//            k = k.next;
//        }
//
//        if(i==null) k.next=j;
//        else k.next=i;
//        return dummy.next;
//    }
//}
