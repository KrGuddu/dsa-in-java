/*  2nd method: Best  [TC: O(n), SC: O(1)]
    Approach: Iterative Sublist Reversal(Disconnect & Reconnect) / Three-Part Linked List Reversal     [This is called Iterative Reversal with Disconnect & Reconnect]

Que Meaning: ll ke left and right ke bich ke list ko reverse karo and then attched karo then final list return karo
Sol: left and right ke bich ki list ko break karege[isse 3 list ban jayege] then reverse karege(reverse ke baad head tail and tail head ban jayega) then reverse list ki tail ko 1st list ki tail se, and head ko 3rd list ki head se connect karege

Solution logic:
1. Create a dummy node, initialized temp pointer on it and linked dummy node to original list
2. Break the list b/w left and right
    1. (1 to left) ke bich for loop chalao and temp ko left par le jao
        1. Then, mark temp as tail1
        2. mark temp.next ad head2
    2. (1 to right) ke bich for loop chalao and temp ko right par le jao
        1. Then, mark temp as tail2
        2. mark temp.next as head3
3. Reverse the breakable list   [break karne ke baad head tail bana jayega and tail head ban jayega]
    1. Create a function/method to reverse a list
        1. Take 3-pointers (prev, curr, fwd) and initialized prev and fwd on null and curr on head
        2. Run the loop until curr not reach on null
            1. Move fwd one step ahead to store remaining list-node before breaking
            2. Then, break and connect curr to prev
            3. Move prev and curr one step ahead
        3. return new linked-list   [Yaha prev head & curr tail ban jayega, and fwd null par pahuch jayega]
4. Reconnect all three list
    1. 1st list ki head ko 2nd list ki tail se connect karo
    2. 2nd list ki head2 ko 3rd list ki head3 se connect karo
5. Return the new linked-list [means, dummy node ki next ko return kar denge]


Main logic:
1. Identify four boundary pointers.
2. Disconnect the sublist.
3. Reverse the sublist.
4. Reconnect both ends.
Yahi logic Linked List ke multiple range-reversal problems mein reuse hota hai.


Or, Core technique:
1. Divide the linked list into three parts.
2. Disconnect the middle sublist.
3. Reverse the middle sublist iteratively.
4. Reconnect all three parts.


# Dry Run
Input: 1 -> 2 -> 3 -> 4 -> 5        left = 2, right = 4

Step 1: Identify pointers
    tail1   head2          tail2   head3
      |       |               |       |
      1  ->   2  ->  3  ->    4  ->   5


Step 2: Disconnect
    1 -> null
    2 -> 3 -> 4 -> null
    5 -> null


Step 3: Reverse middle sublist
    1 -> null
    4 -> 3 -> 2 -> null
    5 -> null


Step 4: Reconnect
    tail1.next = tail2;
    1 -> 4 -> 3 -> 2

    head2.next = head3;
    1 -> 4 -> 3 -> 2 -> 5 -> null

    Final Output
    1 -> 4 -> 3 -> 2 -> 5 -> null


4. Complexity Analysis
    Operation	        Complexity
    Find tail1	        O(left)
    Find tail2	        O(right - left + 1)
    Reverse sublist	    O(right - left + 1)
    Reconnect	        O(1)

- Time Complexity: O(n)
- Space Complexity: O(1)
 */


package LinkedList;

public class Reverse_Sublist_Of_LL {
    //2nd method: Best  [TC: O(n), SC: O(1)]
    //Approach: Iterative Sublist Reversal(Disconnect & Reconnect) / Three-Part Linked List Reversal     [This is called Iterative Reversal with Disconnect & Reconnect]
    public static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        //ListNode fwd = null;      //Also use here and update in while loop

        while (curr != null) {
            ListNode fwd = curr.next; // Save next node
            curr.next = prev;         // Reverse link
            prev = curr;              // Move prev
            curr = fwd;               // Move curr
        }
        return prev;                  // New head
    }
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        dummy.next = head;

        //Identify all boundary pointers and store it before breaking list
        for (int i = 1; i < left; i++) {// Reach node just before left
            temp = temp.next;
        }
        ListNode tail1 = temp;       //Store tail1  // Node before sublist
        ListNode head2 = temp.next;   //Store head2 // This is First node to reverse

        for (int i = 0; i < right - left + 1; i++) {// Reach node at right position         //Also we write:  [ temp = dummy;  for(int i=1; i<=r; i++) {temp = temp.next;} ]    =>temp = dummy means temp ko bapas se dummy par le gya.
            temp = temp.next;
        }
        ListNode tail2 = temp;           //Store tail2  // This is Last node to reverse
        ListNode head3 = temp.next;        //Store head3    // Node after sublist

        // Disconnect sublist
        tail1.next = null;
        tail2.next = null;

        // Reverse sublist      [Reverse ke baad head2 tail and tail2 head ban jayega]
        reverse(head2);

        // Reconnect all parts
        tail1.next = tail2;
        head2.next = head3;

        return dummy.next;
    }


    //2nd method: By Sir        [Approach: Iterative Sublist Reversal   [TC: O(n), SC: O(1)]]
    public static Node reverse(Node head){
        Node prev = null;
        Node curr = head;
        Node fwd = null;
        while(curr!=null){
            fwd = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fwd;
        }
        return prev;
    }
    Node reverseBetween(int l, int r, Node head) {      //here we consider a as left, and b as right.
        Node dummy = new Node(-1);
        Node temp = dummy;
        dummy.next = head;

        for(int i=1;i<=l-1;i++){
            temp = temp.next;
        }
        Node tail1 = temp;
        Node head2 = temp.next;

        for(int i=1;i<=r-l+1;i++){      //Also we write:  [ temp = dummy;  for(int i=1; i<=r; i++) {temp = temp.next;} ]        =>temp = dummy means temp ko bapas se dummy par le gya.
            temp = temp.next;
        }
        Node tail2 = temp;
        Node head3 = temp.next;

        tail1.next = null;
        tail2.next = null;

        reverse(head2);

        tail1.next = tail2;
        head2.next = head3;
        return dummy.next;
    }


    //1st method
    // Node reverseBetween(int a, int b, Node head) {
    //     ArrayList<Node> arr = new ArrayList<>();
    //     Node temp = head;

    //     while(temp!=null){
    //         arr.add(temp);
    //         temp = temp.next;
    //     }

    //     int i = a-1, j = b-1;
    //     while(i<j){
    //         //swap
    //         Node t1 = arr.get(i);
    //         Node t2 = arr.get(j);
    //         arr.set(i,t2);
    //         arr.set(j,t1);
    //         i++;
    //         j--;
    //     }

    //     for(i=0;i<arr.size();i++){
    //         arr.get(i).next = (i==arr.size()-1) ? null : arr.get(i+1);
    //     }
    //     return arr.get(0);
    // }

}
