/* Approach: Length Difference + Two Pointers    [TC: O(n + m), SC: O(1)]

Important concepts to remember
1. Never compare temp1.val == temp2.val for intersection. Compare temp1 == temp2.
2. Intersection means same node in memory, not same value.
3. Longer list ka pointer advance karne se dono pointers equal distance par aa jaate hain.
4. No intersection hone par dono pointers eventually null par milenge.
5. temp1 != temp2 loop automatically handles both intersection and no-intersection cases.

Interview explanation:
"We first calculate the lengths of both linked lists. Then we move the pointer of the longer list ahead by the difference in lengths. After aligning both pointers, we traverse them simultaneously. The first node where both pointers become equal is the intersection node. If no intersection exists, both eventually become null."
 */


package LinkedList;
class ListNode{         // user defined data type
    int val;
    ListNode next;      // null
    ListNode(int val){
        this.val = val;
    }
}

public class Intersection_Of_Two_LL {
    public ListNode getIntersectionNode(ListNode head1, ListNode head2) {
        //Use this to find length of 1st linked-list
        int len1 = 0;
        ListNode temp1 = head1;
        while (temp1 != null) {
            temp1 = temp1.next;
            len1++;
        }

        //for 2nd linkedlist's length
        int len2 = 0;
        ListNode temp2 = head2;
        while (temp2 != null) {
            temp2 = temp2.next;
            len2++;
        }

        temp1 = head1;                                      //∵ dono temp null par chala gya tha to bapas se dono temp ko head par le ayege.
        temp2 = head2;
        if (len1 > len2) {                                  // temp1 ko aage bhejenge
            for (int i = 1; i <= len1 - len2; i++) {        //ex: len1=7, len2=5 then 7-5=2 means i ko 2 se badha diya jisse dono ki length same ho gaye and dono ki temp same index se start hogi jisse dono ek dusre ko ek point par intersect karegi.
                temp1 = temp1.next;
            }
        } else {                                            // temp2 ko aage bhejenge
            for (int i = 1; i <= len2 - len1; i++) {
                temp2 = temp2.next;
            }
        }
        while (temp1 != temp2) {                           //jabtak temp1 and temp2 equal na ho jate hai tab tak dono ko aage badhate raho and jaha par equal ho jaye usi node ko return kar do
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        return temp1;                                      //chuki, temp1 and temp2 dono ek hi node par hai to temp1 ya temp2 dono me se kisi ko v return kar skte hai.
    }

    public static void main(String[] args) {
//        getIntersectionNode(a,b);
    }
}


/*
When length is difference: sabse pahle dono linked-list ka length nikalege and then dono ka difference nikalege fir jitna difference ayega utne se big linked-list ki node ko age badhayege taki dono linked-list kisi point par ek dusre ko intersect kar sake, and jaha intersect karega uska node return kar denge.
agar question kahe kux ayese node hai jo dono me common hai means dono list ek dusre ko common node par intersect kar rhi hai to uss question ka solution yehi hogi.
 */


/* Solution Steps
Step 1: Dono Linked Lists ki length calculate karo
Step 2: Dono pointers ko head par reset karo
Step 3: Length difference calculate karke longer list ko aage badhao
        Suppose:
        - List 1 length = 7
        - List 2 length = 5
        Difference = 7 - 5 = 2
        Matlab longer list ke pointer ko 2 steps aage move karenge.

        Why?
        - Ab dono pointers ke paas intersection tak pahunchne ke liye equal number of nodes honge.

Step 4: Dono pointers ko simultaneously move karo
        Ab dono pointers ko ek-ek step aage badhao jab tak:
        - Dono same node par na pahunch jaayein.
        - Ya dono null na ho jaayein.
        Important: temp1 != temp2 node references compare karta hai, node ki values nahi.
        Example: Dono nodes ki value 8 ho sakti hai, lekin agar woh alag nodes hain, toh intersection nahi hai.

Step 5: Intersection node return karo
        - Agar intersection mil gaya → common node return hoga.
        - Agar intersection nahi mila → null return hoga.


# Dry Run
List A:
        head1
          |
          v
        +---+    +---+    +---+    +---+    +----+
        | 1 | -> | 2 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +----+
                            ^
                            |
                          COMMON

List B:
        head2
          |
          v
        +---+    +---+    +---+    +---+    +---+    +----+
        | 3 | -> | 4 | -> | 5 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +---+    +----+
                                      ^
                                      |
                                    COMMON
Step 1: Dono Linked Lists ki length calculate karo
        len1 = 5
        len2 = 6
        Intersection = Node(8)

Step 2: Dono pointers ko head par reset karo

Step 3: Length difference calculate karke longer list ko aage badhao
Difference = len2 - len1 = 6 - 5 = 1
List B is longer, so move temp2 one step forward.

Before movement:
List A:
        temp1
          |
          v
        +---+    +---+    +---+    +---+    +----+
        | 1 | -> | 2 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +----+

List B:
        temp2
          |
          v
        +---+    +---+    +---+    +---+    +---+    +----+
        | 3 | -> | 4 | -> | 5 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +---+    +----+


After moving temp2 one step:
List A:
        temp1
          |
          v
        +---+    +---+    +---+    +---+    +----+
        | 1 | -> | 2 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +----+

List B:
                  temp2
                    |
                    v
        +---+    +---+    +---+    +---+    +---+    +----+
        | 3 | -> | 4 | -> | 5 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +---+    +----+

Both have equal remaining length = 5

Step 4: Dono pointers ko simultaneously move karo
Initial position:
List A:
        temp1
          |
          v
        +---+    +---+    +---+    +---+    +----+
        | 1 | -> | 2 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +----+


List B:
                  temp2
                    |
                    v
        +---+    +---+    +---+    +---+    +---+    +----+
        | 3 | -> | 4 | -> | 5 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +---+    +----+



Iteration 1: Both move one step forward
List A:
                  temp1
                    |
                    v
        +---+    +---+    +---+    +---+    +----+
        | 1 | -> | 2 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +----+


List B:
                           temp2
                             |
                             v
        +---+    +---+    +---+    +---+    +---+    +----+
        | 3 | -> | 4 | -> | 5 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +---+    +----+


temp1.val = 2
temp2.val = 5
temp1 != temp2  => true


Iteration 2: Both move one step forward
List A:
                           temp1
                             |
                             v
        +---+    +---+    +---+    +---+    +----+
        | 1 | -> | 2 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +----+


List B:
                                      temp2
                                        |
                                        v
        +---+    +---+    +---+    +---+    +---+    +----+
        | 3 | -> | 4 | -> | 5 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +---+    +----+


temp1.val = 8
temp2.val = 8
temp1 == temp2  => true

Intersection Found!
Important: Both pointers are now pointing to the same physical node (Node 8), not just nodes having equal values.


Step 5: Intersection node return karo
List A:
                                 temp1
                                   |
                                   v
        +---+    +---+    +---+    +---+    +----+
        | 1 | -> | 2 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +----+
                            ^
                            |
                          COMMON
                            |
                            v
        +---+    +---+    +---+    +---+    +---+    +----+
        | 3 | -> | 4 | -> | 5 | -> | 8 | -> | 9 | -> | 10 | -> NULL
        +---+    +---+    +---+    +---+    +---+    +----+
                                      ^
                                      |
                                    temp2

Final Answer:
Intersection Node = 8

 */