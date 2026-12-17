/* Approach2: Iteration(DFS approach) + Recursion(Tail-returning approach)     [TC: O(N), AS: O(N) worst case]      =>Recommended
Hamare previous code mein problem thi ki har child list ka last node find karne ke liye baar-baar traversal karna padta tha.
Optimized approach mein hum recursion se hi flattened child list ka tail (last node) return karwa lenge.


## Main Code Logic
1. head == null → Return null.
2. flattenDFS(head) → Flatten the list and return its tail.
3. next = curr.next → Save original next node.
4. Child exists → Recursively flatten child list and get its tail.
5. curr.child = null → Remove child pointer.
6. curr.next = childHead → Connect current node to child.
7. childHead.prev = curr → Update backward link.
8. childTail.next = next → Connect child tail to original next.
9. next.prev = childTail → Update backward link if next exists.
10. tail = childTail → Update last node.
11. Move to original next node.
12. Return tail.


# Why O(N)?
Har node ko process kiya jata hai aur har node par tail find karne ke liye repeated traversal nahi hota.

# Interview mein kya use karna chahiye?
Optimized DFS approach. Isme recursion se child list ka tail directly mil jata hai, isliye extra traversal avoid hota hai.

Important: Dono approaches DFS hain. Difference sirf itna hai ki optimized approach recursive function se flattened list ka tail bhi return karwati hai.
 */


//package LinkedList;
////Approach2: Iteration(DFS approach) + Recursion(Tail-returning approach)     [TC: O(N), AS: O(N) worst case]   =>Recommended
//public class FlattenMultilevel_DLL_Optimized {
//    public Node flatten(Node head) {
//        if (head == null) return null;
//        flattenDFS(head);
//        return head;
//    }
//    private Node flattenDFS(Node curr) {        // Returns the last node (tail) of the flattened list
//        Node tail = curr;
//        while (curr != null) {
//            Node next = curr.next;
//            if (curr.child != null) {           // If child exists
//                Node childHead = curr.child;    // Recursively flatten child and get its tail
//                Node childTail = flattenDFS(childHead);
//
//                curr.child = null;              // Remove child pointer
//
//                curr.next = childHead;          // Connect current node to child list
//                childHead.prev = curr;
//
//                childTail.next = next;          // Connect child tail to original next
//                if (next != null) next.prev = childTail;
//
//                tail = childTail;               // Update tail
//            }
//            else tail = curr;
//            curr = next;                        // Move to original next node
//        }
//        return tail;
//    }
//}
