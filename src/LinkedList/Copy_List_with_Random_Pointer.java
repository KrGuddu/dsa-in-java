//The best solution as well of this question.   //Ye solution hashmap se v best hai qki hashmap me T.C.: O(n), A.S.: O(n) lagta hai but hashmap ka solution isse easy hai.

/* Approach: Interweaving(In-place Cloning) Linked List Approach / Weaving Nodes Approach (Three Passes Approach)      [TC: O(N), AS: O(1)]
Note: Ye problem ka optimal approach hai. Ismein HashMap use kiye bina original linked list ki deep copy banate hain.

## Question ka meaning
Ek linked list di hai jisme har node ke paas 2 pointers hain:
- next → Next node ko point karta hai.
- random → Kisi bhi node ko point kar sakta hai, ya null ho sakta hai.

Humein iska Deep Copy banana hai.


# Matlab:
- Har node ka new object create karna hai.
- Values same honi chahiye.
- next connections same hone chahiye.
- random connections bhi same hone chahiye.
- Original linked list change nahi rehni chahiye.

## 4 main steps of this approach
Step 1. Deep Copy: Original list ke har node ka new node create karo, abhi sirf next connections banao.
        Original:  1 → 2 → 3
        Copy:      1' → 2' → 3'


Step 2. Merge / Interweave: Original aur copied nodes ko alternatively connect karo.
        1 → 1' → 2 → 2' → 3 → 3'


Step 3. Random Connections: Copied node ka random pointer set karo:
        temp2.random = temp1.random.next;

        Reason: Original node ka random jis node par point karta hai, uske immediately baad uska copied node hai.

Step 4. Split/Unweaving : Merged list ko separate karo.
        Original: 1 → 2 → 3
        Copy:     1' → 2' → 3'

## Main Code Logic
1. deepCopy(): Traverse original list and create a new node for every original node. Connect copied nodes using next.
2. merge(): Interweave original and copied nodes alternatively: Original → Copy → Original → Copy.
3. randomConnections(): Set copied node's random pointer using temp2.random = temp1.random.next. If original random is null, copied random is also null.
4. split(): Separate the interweaved list into original and copied linked lists. Restore original next connections.
5. Return: Return head2, the copied linked list.


## Important Code Explanation
Ye line sabse important hai:
temp2.random = temp1.random.next;

Example:
    Original:
    1 → 2 → 3
     ↘
       3

Copied:
    1' → 2' → 3'


Agar original node 1 ka random node 3 hai, toh:
    temp1.random = 3
    temp1.random.next = 3'

    Isliye copied node 1' ka random 3' par point karega.


## Complexity:-
TC: O(N), AS: O(1)

Note: O(1) auxiliary space ka matlab hai ki copied nodes ke alawa koi extra data structure use nahi kiya. Copied linked list ke liye O(N) space toh lagega hi.

Iss implementation ka logic correct hai. merge() aur split() mein kuch dummy nodes unnecessary hain, lekin correctness par effect nahi padta.
 */


//package LinkedList;
//class Node {
//    int val;
//    Node next;
//    Node random;
//
//    public Node(int val) {
//        this.val = val;
//        this.next = null;
//        this.random = null;
//    }
//}
//
//public class Copy_List_with_Random_Pointer {
//    // Step 1: Create a deep copy using only next pointers
//    public Node deepCopy(Node head1) {
//        Node temp1 = head1;
//        Node head2 = new Node(-1);          // Dummy node for copied list
//        Node temp2 = head2;
//
//        while (temp1 != null) {
//            Node t = new Node(temp1.val);       // Create copy of current node
//            temp2.next = t;                     // Attach copied node
//            temp2 = temp2.next;
//            temp1 = temp1.next;                 // Move original pointer
//        }
//        return head2.next;                      // Return copied list
//    }
//
//    // Step 2: Interweave original and copied nodes
//    public void merge(Node head1, Node head2) {
//        Node dummy = new Node(-1);
//        Node temp = dummy;
//        Node temp1 = head1;
//        Node temp2 = head2;
//
//        while (temp2 != null) {
//            temp.next = temp1;                  // Attach original node
//            temp1 = temp1.next;
//            temp = temp.next;
//
//            temp.next = temp2;                  // Attach copied node
//            temp2 = temp2.next;
//            temp = temp.next;
//        }
//    }
//
//    // Step 3: Assign random pointers to copied nodes
//    public void randomConnections(Node head1, Node head2) {
//        Node temp1 = head1;
//        Node temp2 = head2;
//
//        while (temp1 != null && temp2 != null) {
//            if (temp1.random == null) temp2.random = null;      // Original random is null
//            else temp2.random = temp1.random.next;              // Original random's next is its copied node
//            temp1 = temp1.next.next;                            // Move to next original node
//            if (temp2.next != null) temp2 = temp2.next.next;    // Move to next copied node
//        }
//    }
//
//    // Step 4: Separate original and copied lists
//    public void split(Node head1) {
//        Node dummy1 = new Node(-1);             // Original list dummy
//        Node temp1 = dummy1;
//        Node dummy2 = new Node(-1);             // Copied list dummy
//        Node temp2 = dummy2;
//        Node temp = head1;                          // Traverse merged list
//
//        while (temp != null) {
//            temp1.next = temp;                      // Attach original node
//            temp = temp.next;
//            temp1 = temp1.next;
//
//            temp2.next = temp;                      // Attach copied node
//            temp = temp.next;
//            temp2 = temp2.next;
//        }
//        temp1.next = null;                          // End original list
//    }
//
//    public Node copyRandomList(Node head1) {
//        Node head2 = deepCopy(head1);               // Step 1: Create copied list without random pointers
//        merge(head1, head2);                        // Step 2: Merge original and copied nodes alternatively
//        randomConnections(head1, head2);            // Step 3: Assign random pointers to copied nodes
//        split(head1);                               // Step 4: Split merged list into two separate lists
//        return head2;                               // Return deep copied list
//    }
//}


//Note: By default deep copy ki random null hoti hai