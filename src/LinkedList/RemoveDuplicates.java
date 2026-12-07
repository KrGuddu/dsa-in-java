/* Approach: Two-pointer approach
   TC: O(n)	=> Each node is visited once
   AS: O(1)	=> Only two pointers used

Important distinction:
    Statement	        Meaning
    return head	        Complete modified linked list return
    return i	        Sirf last unique node se list return
    i.next = null	    Last unique node ke baad list terminate
 */


package LinkedList;
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}
public class RemoveDuplicates {
    //It will give Runtime Error: NullPointerException
//    Node removeDuplicates(Node head) {
//        Node i = head;
//        Node j = head;
//
//        while(j != null){
//            if(i.data==j.data) j = j.next;
//            else {
//                i.next = j;
//                i = j;
//            }
//        }
//        i.next = j;
//        return head;
//    }

    //Correct code
    Node removeDuplicates(Node head) {
        if (head == null) return null;  //Edge Case
        Node i = head;
        // Node j = head;
        Node j = head.next;         //Both start at the same node; better to start j=head.next  ==>isse ek iteration kam chalege.

        while(j != null){
            if(i.data==j.data) {
                j = j.next;         // Skip duplicate
            }
            else {
                i.next = j;         // Connect unique node
                i = j;              // Update last unique node      [Que: why use i=j;]
                j=j.next;           // Move to next node
            }
        }
        i.next = null;              // Remove remaining duplicate links [Means, Last unique node ke baad list terminate]
        return head;
    }
}



/* Dry run
            Index:  1    2    3    4    5    6    7    8    9    10
            Data:   1 -> 1 -> 1 -> 2 -> 2 -> 3 -> 4 -> 4 -> 4 -> 4 -> null

Initially:  [jab Node j=head.next; lenge tab ek iteration kam chalege]
           head
            |
            1 -> 1 -> 1 -> 2 -> 2 -> 3 -> 4 -> 4 -> 4 -> 4 -> null
            |
           i, j


Duplicates skip hote jayenge aur unique nodes connect honge.        [if(i.data==j.data) j = j.next;]
            i
            |
            1 -> 1 -> 1 -> 2 -> 2 -> 3 -> 4 -> 4 -> 4 -> 4 -> null
                 |
                 j


            i
            |
            1 -> 1 -> 1 -> 2 -> 2 -> 3 -> 4 -> 4 -> 4 -> 4 -> null
                      |
                      j


            i
            |
            1 -> 1 -> 1 -> 2 -> 2 -> 3 -> 4 -> 4 -> 4 -> 4 -> null
                           |
                           j


                 i
                 |
            1 -> 2 -> 2 -> 3 -> 4 -> 4 -> 4 -> 4 -> null            [else i.next = j; i = j; j=j.next;]
                 |
                 j


Similarly ye kam hota jayega
            head
             |
             1 -> 2 -> 3 -> 4 -> 4 -> 4 -> 4 -> null
                           |
                           i
                                                |
                                                j = null


jab j null par pahuch jayega tab loop terminate ho jayega   =>[But, isme avi v last duplicate bacha hua hai]
So, Ab i.next = null execute hoga:


Final linked list:
            head
             |
             1 -> 2 -> 3 -> 4 -> null
                            |
                            i
 */

