/* Que purpose: Given list ko ayesa grouping/rearrange karo jisse Odd indexing-node pahle and even-indexing node baad me ho.   [list ki 1,3,5... node odd index, 2,4,6... node even index ko represent kar rha hai]
Solution logic (1st method):
1. create two node(one for odd and another for even) and initialize 3-pointers
2. run loop until original list get null
    For odd indexing node
    1. connect dummy node1 to list
    2. move t one step ahead
    3. move t1 one step ahead

    For even indexing node
    1. connect dummy node2 to list
    2. move t one step ahead
    3. move t2 one step ahead
3. connect odd-indexing tail (t1.next) to even-indexing head(even.next).
4. return new list
 */

package LinkedList;
public class OddEvenLL {
    //1st method
    public ListNode oddEvenList(ListNode head) {
        ListNode odd = new ListNode(-1);
        ListNode even = new ListNode(-1);
        ListNode t1 = odd;
        ListNode t2 = even;
        ListNode t = head;
        while(t!=null){
            t1.next = t;
            t = t.next;
            t1 = t1.next;
            t2.next = t;
            if(t!=null) t = t.next;
            t2 = t2.next;
        }
        t1.next = even.next;
        return odd.next;
    }

    //2nd method: ArrayList of node       1:58:00

    public static void main(String[] args) {

    }
}