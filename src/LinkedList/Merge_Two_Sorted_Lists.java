// TC: O(m+n), AS: O(1)
/* Solution Logic:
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


package LinkedList;
//class Node{
//    int data;
//    Node next;
//    Node(int d) {
//        data = d;
//        next = null;
//    }
//}

public class Merge_Two_Sorted_Lists {
    Node sortedMerge(Node head1, Node head2) {
        Node i = head1;
        Node j = head2;
        Node dummy = new Node(-1);                //dummy node me kux v value de skte hai, does not matter.
        Node k = dummy;

        while(i != null && j != null){              //Jabtak i and j null tak nhi pahuch jata tabtak loop chalao
            if(i.data <= j.data){                   //Agar i ki data j ki data se kam ya equal hai tab k ki next ko i par le jao, i++ karo, k++ karo.       //In linked-list i++ means: i = i.next; j++ means: j=j.next; k++ means: k=k.next;
                k.next = i;
                i = i.next;
            }
            else{                                   //Otherwise, k ki next ko j par le jao, j++ karo, k++ karo.
                k.next = j;
                j = j.next;
            }
            k = k.next;                             //If i don't want to write here k = k.next; then need to write this under if and else statement.
        }

        if(i==null) k.next=j;                       //Agar i null tak pahuch gya to k ki next ko j se add kar do taki j ki baad sare list automatic add ho jayege
        else k.next=i;                              //Otherwise, k ki next ko i par le jao
        return dummy.next;                          //Now, dummy ki next ko return kar do.  //Why dummy.next    => b/q dummy.val is a imaginary node and it's value is -1 so jab ham dummy return karege to final list me -1 bala node v add ho jayega jisko avoid karne ke liye dummy.next karte hai.
    }
}
