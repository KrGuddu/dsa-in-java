/*
## Is approach ka naam kya hai?
DFS + Recursion
- Traversal: Iterative.
- Child flattening: Recursive.
- Technique: Depth First Search (DFS).
- Flattening order: Depth-first, parent ke immediately baad child.


Interview ke liye important takeaway: Is problem mein 3 pointer operations yaad rakho:
1. curr.next = childHead
2. childTail.next = originalNext
3. originalNext.prev = childTail
Aur child pointer ko null karna mat bhoolna.

Ek aur important point: Ye approach correct hai, lekin O(N²) worst-case time complexity hai. O(N) solution ke liye recursive DFS mein tail return karne wali technique use kar sakte hain, jisme baar-baar child list ka last node traverse nahi karna padta.


## Time and Space Complexity
Let N = total number of nodes.
TC: O(N²) worst case, AS: O(N) worst case


Time O(N²) kyun?
Har child list ko insert karte waqt: while(temp.next != null) temp = temp.next;
Last node find karne ke liye traversal karna padta hai. Agar multiple child lists hain, toh ye repeated traversal worst case mein O(N²) ho sakta hai.

Space O(N) kyun?
Recursive calls ka stack use ho raha hai. Maximum nesting depth N ho sakti hai.
 */


/*
## Problem kya keh raha hai?
Har node ke paas 4 properties hain:
- val → Node ki value.
- prev → Previous node.
- next → Next node.
- child → Child linked list ka head.

Ex:     1 ⇄ 2 ⇄ 3 ⇄ 4
                 |
                 7 ⇄ 8
                     |
                     11 ⇄ 12

Expected output: 1 ⇄ 2 ⇄ 3 ⇄ 7 ⇄ 8 ⇄ 11 ⇄ 12 ⇄ 4
Child lists are inserted immediately after their parent, following depth-first order.

Matlab:
- Child list ko parent ke immediately baad insert karna hai.
- Child ke andar bhi child ho sakta hai.
- Final list mein kisi bhi node ka child nahi rehna chahiye.
- prev aur next dono correctly connected hone chahiye.


## Main logic:
1. Ek pointer(curr) ko head par initialized karege
2. Ek loop chalayege jabtak ki curr null na ho jaye and check karege child hai ya nhi hai
    1. Agar child nhi hai to curr ko aage badhate jayege
    2. Otherwise(Agar child hai to) Original ll ko break karege and child ll ko flatten kar denge
        1. Iske liye sabse pahle original next ko store karege (using fwd pointer)
        2. then break the original ll And
        3. call flatten recursivally and store in c-variable   =>now c become the head of child ll
        4. remove child pointer
        5. connect curr node with child list head (Both next & prev connection)
        6. Find the last node(tail) of flattened child list
            1. Initialize temp pointer on c (head of child ll)
            2. Run loop until temp.next not become null then temp ko badhate jao    => isse temp last node(tail) tak pahuch jayega
        7. child tail ko original next se connect karege (Both next & prev connection)      =>Note: fwd ko prev se connect karne se pahle NullPointerException lagayege qki agar fwd null par hoga to fwd.prev karne par NullPointerException dega qki null ka koe reference nhi hota hai.
    3. curr ko fwd ar le jayege qki agar ll me aage fir se child list mila to ye sare kam fir se karega
    4. Then, return head

Note: Don't forget to handle Empty ll     =>[if(head==null) return head;]


## Code Logic
1. head == null → Empty list, return.
2. curr se linked list traverse karo.
3. Child nahi hai → curr.next par move karo.
4. Child hai → Original next ko fwd mein save karo.
5. Child list ko recursion se flatten karo.
6. curr.child = null → Child pointer remove karo.
7. Current node ko child list ke head se connect karo.
8. Child list ka last node find karo.
9. Child list ke last node ko original next se connect karo.
10. Original next ka prev update karo, agar woh null nahi hai.
11. Original next se traversal continue karo.
12. Flattened linked list return karo.
One-line logic for interview:

"Traverse the doubly linked list. Whenever a child is found, recursively flatten it and insert it between the current node and its original next node, maintaining both prev and next pointers."


## Visual Dry Run
Input:
1 ⇄ 2 ⇄ 3 ⇄ 4
        |
        7 ⇄ 8
             |
             11 ⇄ 12


Step 1: curr = 1
Child nahi hai.
1 → 2


Step 2: curr = 2
Child nahi hai.
2 → 3


Step 3: curr = 3
Child available hai.
Node fwd = curr.next;       // 4
Node c = flatten(curr.child);


Recursive call:
7 ⇄ 8
     |
     11 ⇄ 12


Recursion 7 se start hogi. 8 par child milega, toh 11-12 insert ho jayenge.

Flattened child list:
7 ⇄ 8 ⇄ 11 ⇄ 12


Ab 3 ke baad child list insert:
1 ⇄ 2 ⇄ 3 ⇄ 7 ⇄ 8 ⇄ 11 ⇄ 12 ⇄ 4


Step 4: curr = 4
Child nahi hai. Next null hai.
Loop terminate.

Final output: 1 ⇄ 2 ⇄ 3 ⇄ 7 ⇄ 8 ⇄ 11 ⇄ 12 ⇄ 4
 */


/*
## Code Explanation step by step:
Pehle code ko 4 parts mein divide karte hain.

Part 1: Base condition
if(head == null) return head;
Agar linked list empty hai toh null return kar do.

Part 2: Traverse the linked list
Node curr = head;
while(curr != null)     //curr se poori linked list traverse karenge.

if(curr.child == null) curr = curr.next;        //Agar current node ka child nahi hai toh simply next node par move karo.

Part 3: Child list ko insert karna
else {
    Node fwd = curr.next;
    Node c = flatten(curr.child);

Yahan 2 important operations hain:
- fwd → Current node ka original next store kar liya, kyunki baad mein curr.next change hoga.
- flatten(curr.child) → Child list ko recursively flatten kar diya.

Ab:
curr.child = null;
curr.next = c;
c.prev = curr;

3 operations:
1. Child pointer remove kar diya.
2. Current node ka next child list ke head se connect kar diya.
3. Child head ka previous current node se connect kar diya.


Visual:
Before:
1 ⇄ 2 ⇄ 3 ⇄ 4
        |
        7 ⇄ 8


After inserting child:
1 ⇄ 2 ⇄ 3 ⇄ 7 ⇄ 8
        |
       null (child)


Part 4: Child list ke end ko original next se connect karna
Node temp = c;
while(temp.next != null) temp = temp.next;      //temp ko child list ke last node tak le ja rahe hain.

Example:
7 ⇄ 8 ⇄ 9
        ↑
       temp


Ab original next ko connect karenge:
temp.next = fwd;
if(fwd != null) fwd.prev = temp;

Final connection: 3 ⇄ 7 ⇄ 8 ⇄ 9 ⇄ 4

Yahan:
- temp.next = fwd → Child list ke last node ko original next se connect kiya.
- fwd.prev = temp → Original next ka previous pointer update kiya.

Finally:
curr = fwd;     //Original next node se traversal continue karte hain.
 */

//package LinkedList;
//class Node {
//    public int val;
//    public Node prev;
//    public Node next;
//    public Node child;
//}
//
////Approach: Iteration (DFS approach) + Recursion     [TC: O(N²) worst case, AS: O(N) worst case]
//public class FlattenMultilevel_DLL {
//    public Node flatten(Node head) {
//        if(head==null) return head;                 //Base case - Empty list
//        Node curr = head;
//
//        while(curr!=null){                          // Step 1: Traverse the current linked list
//            if(curr.child==null) curr = curr.next;  // Step 2: If no child exists, move to next node
//            else{                                   // Step 3: If child exist then
//                Node fwd = curr.next;               // Step 4: Save original next before changing pointers
//                Node c = flatten(curr.child);       // Step 5: Recursively flatten the child linked list    =>current ki child me jitne v list ho sab ko singly ll me covert kar ke aa jayega.
//                curr.child = null;                  // Step 6: Remove child pointer     =>flatten ke baad curr par koe child nhi bachega to connection ko remove or null se connect kar denge.
//
//                curr.next = c;                      // Step 7: Connect current node with child list
//                c.prev = curr;
//
//                // Step 8: Find the last node of flattened child list
//                Node temp = c;
//                while(temp.next!=null) temp = temp.next;
//                temp.next = fwd;                    // Step 9: Connect child list's last node to original next
////                fwd.prev = temp;                  // It will give NullPointerException
//                if(fwd!=null) fwd.prev = temp;      // Step 10: Update original next's prev pointer      //fwd.prev karne par nullPointerException aa rhaa hai means it confirm fwd is null and nothing is null.next so, to handle nullPointerException we write if(fwd!=null)
//                curr = fwd;                         // Step 11: Continue from original next node
//            }
//        }
//        return head;                                // Step 12: Return the flattened list
//    }
//}
