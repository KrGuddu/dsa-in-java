/* Solution Steps (2nd method):
1. Create 3-pointers previous, current, forward and initialize curr on head and prev & fwd on null
2. Run loop until curr not reach at null
    1. Move fwd pointer on current.next =>taki ye bachhe hue node ko store/remember karke rakhe nhi to remaining list khoo jayega.
    2. Break & Add: connect curr to frwd
    3. Move all three pointers a step ahead (No need to move fwd b/q fwd ka kam (fwd=curr.next) kar dega)
        1. firstly, move prev to curr
        2. then move curr to fwd
3. Return prev [qki prev ab new list(reverse list) ka head ban chuka hoga]
 */

package LinkedList;
import java.util.ArrayList;

//class Node {
//    int data;
//    Node next;
//
//    Node(int x) {
//        data = x;
//        next = null;
//    }
//}

public class ReverseLL {
    Node reverseList(Node head) {
        //1st method : Using Extra Array(ArrayList Method): T.C.= O(n), A.S.= O(n)
//         Node temp = head;
//         ArrayList<Node> arr = new ArrayList<>();
//         while(temp!=null){
//             arr.add(temp);
//             temp = temp.next;
//         }
//
//         int n = arr.size();
//         for(int i=n-1;i>=1;i--){
//             arr.get(i).next = arr.get(i-1);
//         }
//         arr.get(0).next = null;
//         return arr.get(n-1);

        //2nd method: 3-pointer approach(Iterative way):  T.C.= O(n), A.S.= O(1)       ==>Best for interview
        Node curr = head;
        Node prev = null;
        Node fwd = null;            //We can set fwd on null, or head or anywhere on the list.
        while(curr != null){
            fwd = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fwd;
        }
        return prev;

        //3rd method: Recursive way: T.C.= O(n), A.S.= O(n) =>why n recursive calls → call stack
//         if(head==null || head.next==null) return head;          //Base case
//         Node a = head.next;
//         head.next = null;
//         Node b = reverseList(a);
//         a.next = head;
//         return b;

    }
}