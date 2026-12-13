/* Final Interview-Ready Explanation
    Floyd's Cycle Detection Algorithm (Tortoise and Hare)
    1. Initialize two pointers: slow and fast, both pointing to head.
    2. If fast == null or fast.next == null, the linked list has no cycle, so return false.
    3. Move slow one step and fast two steps forward.
    4. If slow == fast, both pointers have met at the same node, which means a cycle exists. Return true.    [Cycle ke andar fast, slow se relatively 1 step aage move karta hai. Har iteration mein unke beech ka distance 1 node se decrease hota hai, so fast and slow kahi na kahi milega hi aur agr mil gya to cycle exist karta hai. ]
    5. Repeat until they meet or fast reaches the end of the linked list.

One important distinction to remember:
- slow==fast → Cycle exists.
- fast==null or fast.next==null → Cycle does not exist.

Note: fast.next != null check karne se fast.next.next access karte waqt NullPointerException nahi aata.

TC: O(n)    => Each pointer traverses at most linear nodes
SC: O(1)	=> Only two pointers are used
 */

package LinkedList;

public class DetectLoop {                                   //Detect cycle and has cycle both are same things.
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){           //When i move fast with 3x then (fast != null && fast.next != null && fast.next.next != null)
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast) return true;
        }
        return false;
    }
}


//Agar circular linked-list present hai to fast kisi na kisi point par slow par pahuchega-hi-pahuchega means slow==fast hai to cycle present hai otherwise present nhi hai.
//Agar fast ya fast.next kavi null tak pahucha hi nhi means koe ayesa node maujud hai jaha se wo loop/cycle bana rha ho. and agr fast slow se 2x se badh rha ho to fast and slow kisi na kisi point par milgega hi milega jaha se loo create ho rha ho, agar ayesa hai to true return karege otherwise false return karege.
//Why fast move with 2x ? why not 3x, 5x ? ==>> mai fast ko 3x ya 5x etc se v badha skte hai to cycle bala code to chal jayega [bass 3x ke liye (fast != null && fast.next != null && fast.next.next != null) karne hoge, similaryly 5x ke liye v]. But jab cycle/loop linked-list na ho to uss condition me kavi condition change karne hoge. isiliye hame fast ko 2x se move karna hi best hota hai.