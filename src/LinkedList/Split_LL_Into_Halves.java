/* Approach: Fast & Slow Pointer + Circular Linked List Pointer Manipulation    [TC:O(n), AS:O(1)]
Tips: Humein ek Circular Linked List ko split karke do independent Circular Linked Lists banani hain. Sirf middle par next=null karna sufficient nahi hai.

1. Question kya kah raha hai?
Given: Ek Circular Linked List ka head.
Task: Is list ko two circular linked lists mein divide karna hai.

Important conditions:
    1. First list mein original list ke starting nodes hone chahiye.
    2. Second list mein remaining nodes hone chahiye.
    3. Agar total nodes even hain, dono lists equal hongi.
    4. Agar total nodes odd hain, first list mein one extra node hoga.
    5. Dono resulting lists circular honi chahiye.

2. Expected Output
Case 1: Odd number of nodes
        Input: 10 -> 4 -> 9 -> 10 (circular)

        Output:
        First List: 10 -> 4 -> 10 (circular)
        Second List: 9 -> 9 (circular)

        So, First list = 2 nodes | Second list = 1 node

Case 2: Even number of nodes
        Input: 10 -> 4 -> 9 -> 10 -> 10 (circular)

        Output:
        First List: 10 -> 4 -> 10 (circular)
        Second List: 9 -> 10 -> 9 (circular)

        So, First list = 2 nodes | Second list = 2 nodes

3. Important Formula
Agar total nodes N hain:
FirstHalf = [N/2]
SecondHalf = [N/2]

Total nodes	        First list	        Second list
3	                2	                1
4	                2	                2
5	                3	                2
6	                3	                3
7	                4	                3

4. Approach: Fast & Slow Pointer
We will use two pointers:
- slow → moves one step at a time.
- fast → moves two steps at a time.

Goal: Find the middle node and the last node of the original circular list.


5. Code Logic
Step 1. Initialize pointers: Dono pointers head se start karenge.
Step 2. Find middle and last node
Step 3. Handle even number of nodes: Even number of nodes hone par fast pointer ko ek extra step move karna hai, taaki woh last node par pahunch jaaye.
Step 4. Find second list ka head: Slow ke next node se second list start hogi.
Step 5. First list ko circular banao: First list ke last node ko first list ke head se connect karo.
Step 6. Second list ko circular banao: Second list ke last node ko second list ke head se connect karo.
Step 7. 1. If method signature is an Array then Return both heads. like [return new Node[]{head, head2};]
        2. If the method signature is an ArrayList then,
            1. Create an ArrayList
            2. Add both head in Arraylist
            3. Return Arraylist


6. Dry Run – Odd Number of Nodes
Input:      head
             ↓
            10 -> 20 -> 30 -> 40 -> 50
            ↑________________________|


Initial:
    slow = 10
    fast = 10

Iteration	slow	fast
Initial	    10	    10
1	        20	    30
2	        30	    50

Now: fast.next == head
So loop terminates.

Even condition:
if (fast.next.next == head)

False, because fast.next is already head.

Now:
head2 = slow.next;  // 40
slow.next = head;   // 30 -> 10
fast.next = head2;  // 50 -> 40


Final Result
First List:
        10 -> 20 -> 30
        ^           |
        |___________|


Second List:
        40 -> 50
        ^      |
        |______|


First list = 3 nodes
Second list = 2 nodes

7. Dry Run – Even Number of Nodes
Input:
    10 -> 20 -> 30 -> 40
    ^                   |
    |___________________|


Initial:
    slow = 10
    fast = 10


Iteration	slow	fast
Initial	    10	    10
1	        20	    30

Loop terminates because: fast.next.next == head
This condition is true.

Therefore:
fast = fast.next;  // fast = 40

Now:
head2 = slow.next; // 30
slow.next = head;  // 20 -> 10
fast.next = head2; // 40 -> 30


Final:
First List:
        10 -> 20
        ^      |
        |______|


Second List:
        30 -> 40
        ^      |
        |______|


8. Complexity Analysis
    Complexity	        Value	Reason
    Time	            O(N)	Fast pointer traverses the list
    Auxiliary Space	    O(1)	Only pointers are used

Note: Time: O(N) | Auxiliary Space: O(1) (excluding the returned ArrayList, which stores exactly 2 references).
 */


package LinkedList;
import java.util.ArrayList;

public class Split_LL_Into_Halves {
    //Approach: Fast & Slow Pointer + Circular Linked List Pointer Manipulation     [TC:O(n), AS:O(1)]
    public ArrayList<Node> splitList(Node head) {
        ArrayList<Node> ans = new ArrayList<>();
        Node slow=head;
        Node fast=head;

        while(fast.next != head && fast.next.next != head){     // Find middle and last node
            slow=slow.next;
            fast=fast.next.next;
        }
        if(fast.next.next == head){     // Handle even number of nodes   => If even number of nodes, move fast to last node
            fast=fast.next;
        }
        Node head2=slow.next;           // Head of second circular list
        slow.next=head;                 // Make first list circular
        fast.next=head2;                // Make second list circular

        ans.add(head);                  // Store both heads in ArrayList
        ans.add(head2);
        return ans;
    }
}
