/* Important Notes
Critical Point : Jaha par local minimum or local maximum mil jaye wo critical point hota hai.
Local Maximum: Apne aaju and baaju se bada ho
Local Minimum:  Apne aaju and basju se chhota ho

Example:
ll : 1 → 5 → 2 → 8 → 3 → 7 → 1

Critical points:
- 5 → Local Maximum
- 2 → Local Minimum
- 8 → Local Maximum
- 3 → Local Minimum
- 7 → Local Maximum

Note: 1st and last node/index kavi v critical point nhi hoga (qki wo na to local maximum or na hi local minimum hoge. qki iske liye 3-pointers hote chahiye).
 */


/* Approach: Three Pointers + Single Pass Traversal        [TC: O(N), SC: O(1)]
Que. Meaning: Is question mein humein Linked List ke andar Critical Points find karne hain aur unke beech minimum aur maximum distance calculate karna hai.
Sol. Tips: Linked List mein pehle saare Critical Points identify karo, phir consecutive Critical Points ka minimum distance aur first-last Critical Points ka maximum distance return karo.

# Question kya calculate karne ko keh raha hai?
- Do distances find karni hain:

A. Minimum Distance: Consecutive Critical Points ke beech minimum distance.
Critical Point Index: 1, 2, 3, 4, 5
Distances:
    2 - 1 = 1
    3 - 2 = 1
    4 - 3 = 1
    5 - 4 = 1

Minimum Distance = 1


B. Maximum Distance: First aur Last Critical Point ke beech distance.
First Critical Point = Index 1
Last Critical Point  = Index 5

Maximum Distance = 5 - 1 = 4


## Code Logic
1. Initialize a, b, c as three pointers.
2. b ko current node maan kar critical point check karo.
3. Local maximum: b > a && b > c.
4. Local minimum: b < a && b < c.
5. First critical point ka index firstIdx mein store karo.
6. Consecutive critical points ka distance calculate karke minDist update karo.
7. Har critical point par lastIdx update karo.
8. Maximum distance = lastIdx - firstIdx.
9. Agar 2 critical points nahi mile toh [-1, -1] return karo.


## Visual Dry Run
Input: 1 → 5 → 2 → 8 → 3 → 7 → 1

Initial positions:
        a    b    c
        ↓    ↓    ↓
        1 →  5 →  2 → 8 → 3 → 7 → 1


Indexing starts from 0 in the linked list.
Iteration	a	b	c	Critical Point?	    Index
1	        1	5	2	Yes (Max)	        1
2	        5	2	8	Yes (Min)	        2
3	        2	8	3	Yes (Max)	        3
4	        8	3	7	Yes (Min)	        4
5	        3	7	1	Yes (Max)	        5


Step-by-step index updates
Iteration 1:
        b = 5 is a critical point.

        firstIdx = 1
        lastIdx  = 1


Iteration 2:
        b = 2 is a critical point.
        dist = idx - lastIdx = 2 - 1 = 1
        minDist = min(1, 1) = 1
        lastIdx = 2


Iteration 3:
        b = 8 is a critical point.
        dist = 3 - 2 = 1
        minDist = 1
        lastIdx = 3


Iteration 4:
        b = 3 is a critical point.
        dist = 4 - 3 = 1
        minDist = 1
        lastIdx = 4


Iteration 5:
        b = 7 is a critical point.
        dist = 5 - 4 = 1
        minDist = min(1, 1) = 1
        lastIdx = 5

Iteration 6:
        c = null
        So, Traversal continues and ends.


Final calculation
        Minimum Distance = 1
        Maximum Distance = lastIdx - firstIdx = 5 - 1 = 4
        Output: [1, 4]
 */


//package LinkedList;
//public class ListNode {
//    int val;
//    ListNode next;
//    ListNode() {}
//    ListNode(int val) { this.val = val; }
//    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
//}
//
//public class Min_And_Max_NumOf_Nodes_Between_Critical_Points {
//    public int[] nodesBetweenCriticalPoints(ListNode head) {
//        int[] ans = {-1, -1};                               // Step 1: Default answer when less than 2 critical points exist
//
//        // Step 2: Initialize indexes and distances
//        int idx = 1;                                        //idx = 1 isliye qki ye question 0-based indexing hai and initially b-pointer index number 1 par rakhe hai, aur agar b par koe critical point mil gya to pointers move karne se pahle b ko store karna hoga.    //idx har iteration par change hoga (badhta jayega).
//        int firstIdx = -1;                                  //jaha par 1st critical point milega wo first index hoga. isliye first index 1st-critical point milne tak hi update hoga.
//        int lastIdx = -1;                                   //jaha par last criticall point milega wo last index hoga. chuki, last critical point last node tak mil skte hai, isliye last index last tak check check and update karta jayega.
//        int minDist = Integer.MAX_VALUE;                    //Initially b ko 1st index par rkhe hai so idx=1;       //Agar value -1 hai to index exist hi nhi karta hai means it return false.
//
//        // Step 3: Initialize three pointers
//        ListNode a = head;                                  //Previous node
//        ListNode b = a.next;                                //Current node  //Note: Critical point hamesha b ko check karke find karenge.
//        ListNode c = b.next;                                //Next node
//
//        if (c == null) return ans;                          // Less than 3 nodes aye to sidha return=> No critical point possible here.     //qki a head par, b a.next par and c null par pointed hoga, and null par koe v operation perform nhi hoga so sidha return karege.
//
//        while (c != null) {                                 // Step 4: Traverse using three pointers
//            if ((b.val > a.val && b.val > c.val) || (b.val < a.val && b.val < c.val)) {         // Step 5: Check whether current node is a critical point
//                if (firstIdx == -1) firstIdx = idx;         // Store/update first critical point index
//                if (lastIdx != -1) {                        // Calculate distance between consecutive critical points   //lastIdx!=-1 means koe na koe last index mil chuka hai
//                    int dist = idx - lastIdx;               //then distance nikalege
//                    minDist = Math.min(dist, minDist);      //minimum distance update kar denge.
//                }
//                lastIdx = idx;                              // Update last critical point index   //current index(idx) last index par pahuch jayega tab current index ko last index me store kar lenge.
//            }
//            // Step 6: Move to next position
//            idx++;
//            a = a.next;
//            b = b.next;
//            c = c.next;
//        }
//        int maxDist = lastIdx - firstIdx;                   // Step 7: Maximum distance = Last - First critical point
//
//        // Step 8: If fewer than 2 critical points exist, return -1 (A/C to que.)
//        if (maxDist == 0) maxDist = -1;
//        if (minDist == Integer.MAX_VALUE) minDist = -1;
//
//        // Step 9: Store minimum and maximum distances
//        ans[0] = minDist;
//        ans[1] = maxDist;
//
//        return ans;
//    }
//}


/*
This is a singly ll.

one pass means:
local minima means: apne aaju and baju se bada
local maxima means: apne aaju and baju se chhota
critical point: matlab local maxima or local minima present hai ya nhi
minDistance means:
maxDistance means:

Note: 0th and last node kavi v local min or max nhi ho skta hai.
consecutive nodes: It refer to nodes in a linked list or tree that are directly connected to each other without any other nodes in between.

 */