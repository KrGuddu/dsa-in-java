/* Approach: Floyd's Cycle Detection Algorithm (Slow & Fast Pointers)
Is problem ko 2 phases mein solve karenge:
1. Cycle detect karna.
2. Cycle ka starting node find karna.

# Code Logic:
PHASE 1:
slow = 1 step
fast = 2 steps

If slow == fast     Then, Cycle detected    [slow → Head par reset hoga,    fast → Meeting point par hi rahega]

PHASE 2:
slow = head

PHASE 3:
slow = 1 step
fast = 1 step

If slow == fast:    Here, Cycle starting node found

Return slow.data
*/

//package LinkedList;
//
//public class FirstNodeOfLoopInLL {
//    public int cycleStart(Node head) {
//        Node slow = head;
//        Node fast = head;
//
//        while (fast != null && fast.next != null) {     // Step 1: Detect cycle
//            slow = slow.next;
//            fast = fast.next.next;
//
//            if (slow == fast) {                         // Step 2: Cycle detected
//                slow = head;                            // Step 3: Reset slow to head
//                while (slow != fast) {                  // Step 4: Find starting node
//                    slow = slow.next;
//                    fast = fast.next;
//                }
//                return slow.data;                       // Step 5: Return cycle starting node
//            }
//        }
//        return -1;                                      // No cycle
//    }
//}


/* Most Important Concept: Why does resetting slow to head work?
Maan lo:
- L = Head se cycle starting node tak distance.
- C = Cycle ki length.
- X = Cycle starting node se meeting point tak distance.

Jab slow aur fast milte hain, mathematically:
    L = kC-X

Iska matlab hai ki meeting point se fast ko cycle ke andar aage move karne aur head se slow ko aage move karne par dono cycle ke starting node par milenge.
*/
