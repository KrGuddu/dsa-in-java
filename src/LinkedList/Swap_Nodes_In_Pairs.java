/* Solution logic (1st method):
1. Create a dummy node and initialize 3-pointers    [a ko head, b ko head ki next and c ko dummy par rakho]
2. run loop until a and b not reach at null
    1. connect dummy to b
    2. a ko b ki next se connect karo
    3. b ko a se connect karo
    4. a ko c me store karo
    5. 1. a ko move karo
       2. b ko move karo (check condition: agar current a(jo previous b tha) null nhi hai tab b ko move karo)
3. return new node
 */


/*
What is the difference b/w
LC1721. Swapping Nodes in a Linked List: Swapping the values of the kth node from the beginning and the kth node from the end (Ex: head = [1,2,3,4,5], k = 2 then ans: [1,4,3,2,5] )
LC24. Swap Nodes in Pairs: Swapping Nodes(not value) in Pairs (Ex: head = [1,2,3,4] Then Output: [2,1,4,3])
 */

package LinkedList;

public class Swap_Nodes_In_Pairs {
    //1st method: Iterative Approach (3 pointers)       [TC: O(n), AC: O(1)]
    //Main concept: Swap two adjacent nodes by changing their links, not their values.
    public ListNode swapPairs(ListNode head) {
        if (head==null || head.next==null) return head;

        ListNode dummy= new ListNode(-1);
        ListNode a = head;
        ListNode b= head.next;
        ListNode c = dummy;

        while(a!=null && b!=null){
            c.next = b;                 //connect dummy to b
            a.next = b.next;            //connect a to b.next
            b.next = a;                 //connect b to a
            c = a;                      //store a into c
            a = a.next;                 //move a one step ahead
            if(a!=null) b = a.next;     //move b one step ahead
        }
        return dummy.next;
    }

    //2nd method: By breaking & adding node

    public static void main(String[] args) {

    }
}

//Check this on github(Bhaiya) : SwappingNodesInALinkedList

