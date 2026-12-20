/* Approach: Monotonic Stack (Decreasing Stack) + Linked List Reconstruction.    [TC:O(n) =>Every node is pushed and popped at most once. SC:O(n) =>Stack stores Linked List nodes.]

## Question ka meaning
Hame ek Singly Linked List di gayi hai.
Hame un nodes ko remove karna hai jinke right side (aage) mein koi greater value present hai.

Simple words mein:
- Agar kisi node ke right side mein usse bada element hai, toh us node ko remove kar do.
- Agar right side mein koi greater element nahi hai, toh us node ko retain karo.
- Last node hamesha retain/Keep/Save/Hold/Preserve hoga, kyunki uske right side mein koi node nahi hai.

Example
Input: 5 -> 2 -> 13 -> 3 -> 8
Output: 13 -> 8

Explanation:
- 5 remove: right side mein 13 greater hai.
- 2 remove: right side mein 13 greater hai.
- 13 retain: right side mein koi greater value nahi hai.
- 3 remove: right side mein 8 greater hai.
- 8 retain: last node hai.


## Main Logic
1. Create an empty Stack to store Linked List nodes.
2. Initialize temp = head to traverse the Linked List.
3. Traverse the Linked List until temp != null.
4. Check whether the Stack is non-empty and st.peek().val < temp.val.
5. If true, pop the smaller node because a greater value exists on its right side.
6. Repeat Step 4 until the Stack is empty or its top value is greater than or equal to the current node's value.
7. Push the current node into the Stack and move temp to the next node.
8. After traversal, initialize temp = null and reconstruct the Linked List using the Stack.
9. Pop each node from the Stack, connect it to temp using top.next = temp, and update temp = top.
10. Return temp as the new head of the modified Linked List.

## Dry Run (In Short)
Step 1: Traverse and maintain Stack
Current node	    Stack operation	            Stack (Bottom → Top)
5	                Push 5	                    [5]
2	                Push 2	                    [5, 2]
13	                Pop 2, Pop 5, Push 13	    [13]
3	                Push 3	                    [13, 3]
8	                Pop 3, Push 8	            [13, 8]

Final Stack
TOP -> 8
       13

Step 2: Reconstruct Linked List
 */


/*
### Dry Run
Input:
    head
     |
     v
    [5] -> [2] -> [13] -> [3] -> [8] -> null



##Step1: First traversal – Linked List to Stack
Initially:
    Stack<ListNode> st = new Stack<>();
    ListNode temp = head;


INITIAL STATE
LINKED LIST:
        head
         |
         v
        [5] -> [2] -> [13] -> [3] -> [8] -> null
         |
        temp

STACK:
        (empty)


Iteration 1: temp = 5
    while(st.size() > 0 && st.peek().val < temp.val)

Stack empty hai, isliye condition false.
Ab:
st.push(temp);
temp = temp.next;


Result:
LINKED LIST:
        head
         |
         v
        [5] -> [2] -> [13] -> [3] -> [8] -> null
                |
               temp

STACK:
        TOP -> 5


Iteration 2: temp = 2
        Ab compare karo:
        st.peek().val < temp.val
        5 < 2  // false
        Isliye pop nahi hoga.
        st.push(temp) execute hoga.

        LINKED LIST:
        [5] -> [2] -> [13] -> [3] -> [8] -> null
                |      |
                      temp

        STACK:
        TOP -> 2
               5


Yahan temp abhi 2 par hai. Stack mein 5 aur 2 dono nodes ke references hain.

Iteration 3: temp = 13
        Ab yahan actual logic samjho.
        st.peek().val < temp.val
        2 < 13  // true

        True hai, toh: st.pop();
        2 remove ho jayega.

        Ab dobara while condition check hogi:
        5 < 13  // true
        Phir: st.pop();
        5 bhi remove ho jayega.

        Ab Stack empty hai, toh while loop stop ho jayega.

        Uske baad:
        st.push(temp);  // Push 13
        temp = temp.next;


        Result:
        LINKED LIST:
        [5] -> [2] -> [13] -> [3] -> [8] -> null
                                 |
                                temp

        STACK:
        TOP -> 13


Que: 5 aur 2 ko remove kyun kiya?
Kyunki unke right side mein 13 hai, jo dono se greater hai.


Iteration 4: temp = 3
        Compare:
        13 < 3  // false

        Pop nahi hoga.
        3 ko push kar denge.

        STACK:
        TOP -> 3
               13


Iteration 5: temp = 8
        Compare:
        3 < 8  // true
        3 pop ho jayega.

        Ab dobara compare:
        13 < 8  // false
        13 ko retain karenge.

        Ab 8 push hoga.

        STACK:
        TOP -> 8
               13


Traversal Complete
Ab temp = null ho chuka hai.



## Step2: Second traversal – Stack to Linked List   [Ab Stack se Linked List dobara kaise ban rahi hai?]
Yahan hmare code ka second while loop execute hoga:
while(st.size() > 0) {
    ListNode top = st.pop();
    top.next = temp;
    temp = top;
}


Initial condition:
        STACK:
        TOP -> 8
               13

        temp = null


First iteration:
        ListNode top = st.pop();  // 8
        top.next = temp;          // 8.next = null
        temp = top;               // temp = 8


        temp
         |
         v
        [8] -> null


Second iteration:
        ListNode top = st.pop();  // 13
        top.next = temp;          // 13.next = 8
        temp = top;               // temp = 13


        temp
         |
         v
        [13] -> [8] -> null

Ab Stack empty ho gaya.
Return:
return temp;


Final Linked List:
[13] -> [8] -> null



### Summary: Is question mein do different traversals ho rahe hain:
First traversal – Linked List to Stack
    head -> temp -> temp.next -> temp.next ...
    [5] -> [2] -> [13] -> [3] -> [8]
    Stack mein nodes push/pop hote rahenge.


Second traversal – Stack to Linked List
    Stack TOP -> 8 -> 13
    Pop 8, then pop 13.
    Reconnect using top.next = temp.

 */


//package Stacks;
//import java.util.Stack;
//
//public class ListNode {
//    int val;
//    ListNode next;
//    ListNode() {}
//    ListNode(int val) { this.val = val; }
//    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
//}
//
//public class RemoveNodesFromLL {
//    public ListNode removeNodes(ListNode head) {
//        Stack<ListNode> st = new Stack<>();
//        ListNode temp = head;
//
//        while(temp != null) {                                           // Step 1: Traverse the linked list.
//            while(st.size() > 0 && st.peek().val < temp.val) st.pop();  // Remove all smaller nodes from the stack because the current node has a greater value on their right side.    //Note: st.size()>0;  ==>use this to handle underflow error     //Also we use [!stack.isEmpty()]
//            st.push(temp);                                              // Push the current node into the stack.
//            temp = temp.next;                                           // Move to the next node.
//        }
//        while(st.size() > 0) {                                          // Step 2: Reconstruct the linked list using the stack.
//            ListNode top = st.pop();                                    // Remove the top node from the stack.
//            top.next = temp;                                            // Connect the current node to the previously processed node.
//            temp = top;                                                 // Update temp to the current node. It will become the new head of the reconstructed list.
//        }
//        return temp;                                                    // Return the updated head of the linked list.
//    }
//}


/* Idea: Remove a node if there is a node to its right with a greater value.
Example: 5 → 2 → 13 → 3 → 8

5 → remove because 13 is greater
2 → remove because 13 is greater
13 → keep
3 → remove because 8 is greater
8 → keep

Then reconstruct:
Result: 13 → 8
 */