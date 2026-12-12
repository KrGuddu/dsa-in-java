/* Approach1: Sequential Merging (One by One)             [TC: O(NK), AS: O(1)]
You are using the same logic as the Merge Two Sorted Linked Lists problem [LC21].

Steps:
1. Take/Assume the first linked list as result.
2. Merge result with the next linked list.
3. Store the merged linked list back into result.
4. Repeat until all K linked lists are merged.
5. Return result.


# Visual Dry Run
Suppose:
arr[0] = 1 -> 4 -> 7 -> null
arr[1] = 2 -> 5 -> 8 -> null
arr[2] = 3 -> 6 -> 9 -> null

Step 1: Initialize
        result = arr[0]
        So, result: 1 -> 4 -> 7 -> null


Step 2: Merge result with arr[1]
        result: 1 -> 4 -> 7
        arr[1]: 2 -> 5 -> 8

        After merge: 1 -> 2 -> 4 -> 5 -> 7 -> 8 -> null

Update:
result = merge(result, arr[i]);

Step 3: Merge result with arr[2]
        result: 1 -> 2 -> 4 -> 5 -> 7 -> 8
        arr[2]: 3 -> 6 -> 9

        After merge: 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8 -> 9 -> null
        Final output: 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8 -> 9 -> null


3. Complexity Analysis
Let:
- K = Number of linked lists.
- N = Total number of nodes across all linked lists.

In my approach:
        Operation	                    Time
        Merge list 1 and 2	            O(2N/K)
        Merge result with list 3	    O(3N/K)
        Merge result with list 4	    O(4N/K)
        ...	                            ...
        Final merge	                    O(N)

For approximately equal-sized lists:
T(N,K) = O[N/K(2+3+...+K)]

Therefore:
Time Complexity: O(NK)
Auxiliary Space: O(1)

Your implementation rearranges existing nodes instead of creating new data nodes. The dummy node uses constant space.


# Is this the optimal approach?
No. Your approach is correct, but it is not optimal for large K.

There are three common approaches:
    Approach	                        Time Complexity	    Space
    Sequential merging (your code)	    O(NK)	            O(1)
    Divide & Conquer	                O(N log K)	        O(log K) recursive
    Min Heap	                        O(N log K)	        O(K)

Recommended: Divide & Conquer

# Why?
Instead of merging lists one by one, merge them in pairs.
Initially:  L1   L2   L3   L4   L5   L6   L7   L8

Round 1:       M1        M2        M3        M4

Round 2:            M5                  M6

Round 3:                   Final


Each round merges lists of approximately equal size. There are O(log K) rounds, and each round processes O(N) nodes.

Total: O(Nlog K)

5. Important observation in your code
This line:          Node result = arr[0];
And this line:      result = merge(result, arr[i]);


Are the core of your approach.
You are not creating a new linked list for every merge. You are reusing and rearranging the existing nodes.
My recommendation: Keep your sequential merging solution in your DSA revision notes because it builds on the two-list merge concept. Then implement Divide & Conquer as the optimized solution.
 */


/* Approach2: Pairwise Merging (Bottom-up approach)         [TC: O(NK), AS: O(K)]
Solution Steps:
1. Store all list heads in ArrayList.
2. Pick and remove last two lists.
3. Merge both lists.
4. Add merged list back to ArrayList.
5. Repeat until only one list remains.
6. Return the final list.

Important: remove(index) directly returns the removed element, so separate get() and remove() calls are unnecessary.


1. Understand the approach
In your GFG solution, you were merging lists sequentially:
L1 + L2 = M1
M1 + L3 = M2
M2 + L4 = M3


In this LeetCode solution, you are merging the last two lists repeatedly:
    L1,   L2,   L3,   L4
        ↓           ↓
       M1          M2
              ↓
         Final merge


Important: Your current implementation is not balanced Divide & Conquer. It merges the last two lists and appends the result to the end. This is still sequential merging, just in a different order.

2. Dry Run
Input:
L1 = 1 -> 4 -> 7
L2 = 2 -> 5 -> 8
L3 = 3 -> 6 -> 9
L4 = 0 -> 10 -> 11


Initially:
arr = [L1, L2, L3, L4],     size (K) = 4


Iteration 1
    ListNode a = arr.remove(arr.size() - 1);    // L4
    ListNode b = arr.remove(arr.size() - 1);    // L3
    ListNode c = merge(a, b);
    arr.add(c);

    Before: [L1, L2, L3, L4]
    Merge: L4 + L3
    After: [L1, L2, M1]
    M1 = 0 -> 3 -> 6 -> 9 -> 10 -> 11


Iteration 2
    Before: [L1, L2, M1]
    Merge: M1 + L2
    After: [L1, M2]

    Iteration 3
    Before: [L1, M2]
    Merge: M2 + L1
    After: [M3]

Final: 0 -> 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8 -> 9 -> 10 -> 11


3. Complexity Analysis
Let:
- N = Total number of nodes.
- K = Number of linked lists.

Your current approach:
Complexity	        Value
Time	            O(N × K)
Auxiliary space	    O(K)

Why O(N × K)?
Because the merged list keeps growing, and you repeatedly traverse previously merged nodes.
The ArrayList operations themselves are not the main cost; merging dominates.

4. Small improvement in your code
Your observation about remove() is correct.

Instead of:
ListNode a = arr.get(arr.size() - 1);
arr.remove(arr.size() - 1);

Use:
ListNode a = arr.remove(arr.size() - 1);
ArrayList.remove(index) returns the removed element.

But there is another issue: your code throws an exception when lists contains only null lists? No, the merge logic handles that. However, if lists.length == 0, you return null correctly.

If you want to make the code safe for every case, add:
if (lists == null || lists.length == 0) return null;
if (lists.length == 1) return lists[0];
 */


/* Approach3: Balanced Pairwise Merging (Divide & Conquer)      [TC:O(NK log K), AS:O(1)]
The main idea is: Break a big problem into smaller subproblems, solve those subproblems, and combine their results.

Code logic:
In Merge K Sorted Lists:
1. Divide K linked lists into pairs.
2. Merge each pair into one sorted linked list.
3. Repeat the process on the merged lists.
4. Continue until only one sorted linked list remains.


1. Core logic in steps (Visual Dry Run)
Suppose we have 8 linked lists: L1  L2  L3  L4  L5  L6  L7  L8

Step 1: Divide and merge pairs
        L1 + L2 = M1
        L3 + L4 = M2
        L5 + L6 = M3
        L7 + L8 = M4


Step 2: Merge the resulting lists
        M1 + M2 = M5
        M3 + M4 = M6


Step 3: Merge again
        M5 + M6 = M7

Final: M7 = Final Sorted Linked List


2. Code logic of iterative Divide & Conquer
Let's understand the three important parts:

A. Initialize interval
int interval = 1;
int k = lists.length;


- interval = 1: Initially, merge adjacent lists.
- k: Total number of linked lists.

B. Merge pairs
while (interval < k) {
    for (int i = 0; i + interval < k; i += interval * 2) {
        lists[i] = merge(lists[i], lists[i + interval]);
    }
    interval *= 2;
}


Explanation:
    Code	                                    Logic
    while (interval < k)	                    Continue until all lists are merged.
    i = 0	                                    Start from the first list.
    i + interval < k	                        Check whether the second list exists.
    merge(lists[i], lists[i + interval])	    Merge the pair.
    i += interval * 2	                        Move to the next pair.
    interval *= 2	                            Double the interval for the next round.

C. Return final list
return lists[0];

- After all rounds, the first index contains the final merged list.

3. Important: Why do we double the interval?
Consider 8 lists:
Round	    Interval	Pair indices
1	        1	        (0,1), (2,3), (4,5), (6,7)
2	        2	        (0,2), (4,6)
3	        4	        (0,4)

How the interval grows
Round 1 · interval = 1          L1 L2 · L3 L4 · L5 L6 · L7 L8
                                  ↓       ↓       ↓       ↓
Round 2 · interval = 2          M1 · M2 · M3 · M4
                                    ↓       ↓
Round 3 · interval = 4              M5  ·   M6
                                        ↓
Final                                   M7


4. Complexity
- Time: O(Nlog K)
- Auxiliary space: O(1) for this iterative implementation.
- Number of merging rounds: O(log K).
Here, N is the total number of nodes and K is the number of linked lists.

5. Remember this general Divide & Conquer pattern
1. Divide the problem into smaller parts.
2. Solve each smaller part.
3. Combine the results.
4. Repeat until the final result is obtained.


For your DSA notes: The key concept is not simply merging two lists. It is balanced merging — every round combines lists of progressively larger sizes, reducing the number of lists approximately by half.
 */


/* Summary of All Approach          [Approach 3: Balanced Pairwise Merging (Divide & Conquer) is the best overall.]
# Comparison All three approach
    Approach                                    Time Complexity     Auxiliary Space     Verdict
    1. Sequential Merging                       O(NK)               O(1)                Simple, but slower
    2. Pairwise Merging using ArrayList         O(NK)               O(K)                Not optimal
    3. Balanced Pairwise Merging                O(NK log K)         O(1)                Best

Here:
K = Number of linked lists.
N = Average number of nodes in each linked list.

# Why Approach 3 is best
1. Better time complexity
Approach 1 merges lists one by one. Earlier nodes are repeatedly traversed.
Approach 2 also merges one pair at a time without maintaining balanced merging levels.
Approach 3 merges lists in balanced pairs, reducing the number of merging levels to O(log K).

2. Space efficient
Approach 3 modifies the original lists array and reuses existing linked-list nodes.
It requires:
- O(1) auxiliary space for iterative merging.
- No additional ArrayList.
- No additional linked-list nodes apart from the dummy nodes used during merging.

My recommendation: For LeetCode 23 (Merge k Sorted Lists), I recommend Approach 3.

One more interview tip: A Min Heap (PriorityQueue) solution also achieves O(NK log K) time, with O(K) auxiliary space. It is another excellent approach to know.
 */
package LinkedList;
import java.util.*;

//public class Merge_K_Sorted_LL {
//    //Approach1: Sequential Merging (One by One)             [TC: O(NK), AS: O(1)]          =>For Array (gfg) =>good
//    Node mergeKLists(Node[] arr) {
//        if (arr == null || arr.length == 0) return null;
//        Node result = arr[0];                       //Step1: Take/Assume the first linked list as result.
//        for (int i = 1; i < arr.length; i++) {      //Step3: Repeat until all K linked lists are merged.
//            result = merge(result, arr[i]);         //Step2: Merge result with the next ll and store back in result.
//        }
//        return result;                              //Step4: Return result
//    }
//
//
//    //Approach2: Pairwise Merging (Bottom-up approach)         [TC: O(NK), AS: O(K)]        =>for ArrayList (leetcode) =>Best
//    public ListNode mergeKLists(ListNode[] lists) {
//        if (lists == null || lists.length == 0) return null;    // Handle empty input
//
//        ArrayList<ListNode> arr = new ArrayList<>();            // Copy all linked list heads into ArrayList
//        for(ListNode n : lists) arr.add(n);                     //list se ek ek node nikalkar array ke under store kar rhe hai
//
//        while(arr.size()>1){                                    // Continue merging until only one list remains [i.e. jabtak size 1 nhi ho jata tabtak loop chalate raho]
//            // Remove last two lists from ArrayList
//            ListNode a = arr.get(arr.size()-1);
//            arr.remove(arr.size()-1);                    //Also use this, ListNode a = arr.remove(arr.size() - 1);
//            ListNode b = arr.get(arr.size()-1);
//            arr.remove(arr.size()-1);                    //Also use this, ListNode  b= arr.remove(arr.size() - 1);
//
//            ListNode c = merge(a,b);                           // Merge both lists into one sorted list
//            arr.add(c);                                        // Add merged list back to ArrayList
//        }
//        return arr.get(0);                                     // Return the final merged linked list
//    }
//
//    // Approach3: Balanced Pairwise Merging (Divide & Conquer)      [TC:O(NK log K), AS:O(1)]       =>Recommended
//    public ListNode mergeKLists(ListNode[] lists) {
//        if (lists == null || lists.length == 0) return null;
//        int interval = 1;
//        int k = lists.length;
//
//        while (interval < k) {// Merge lists in pairs, doubling interval each round
//            for (int i = 0; i + interval < k; i += interval * 2) {
//                lists[i] = merge(lists[i], lists[i + interval]);// Merge two lists and store result at first index
//            }
//            interval *= 2;// Move to the next merging level
//        }
//        return lists[0];
//    }
//
//    Node merge(Node head1, Node head2) {                //Create a merge method to merge two list
//        Node i = head1;
//        Node j = head2;
//        Node dummy = new Node(-1);
//        Node k = dummy;
//        while(i!=null && j!=null){
//            if(i.data <= j.data){
//                k.next = i;
//                i = i.next;
//            }
//            else{
//                k.next = j;
//                j = j.next;
//            }
//            k = k.next;
//        }
//        if(i==null) k.next = j;
//        else k.next = i;
//        return dummy.next;
//    }
//
//    //2nd method: Timestamp = 3:04:00
//
//}


/* In ArrayList method: Dry run
If ArrayList = [k1, k2, k3, k4]

merge k4 + k3 → c
[k1, k2, c]

merge c + k2 → c
[k1, c]

merge c + k1 → c
[c]
 */

/*
Generally Array aur ArrayList dono mein front/middle par insertion last ke comparison mein inefficient hota hai — especially ArrayList mein.
Reason: ArrayList internally contiguous array use karta hai. Front/middle mein insertion/removal ke baad elements ko shift karna padta hai.

Isi wajah se current code mein:
arr.remove(arr.size() - 1);
arr.add(c);

Jo ki achha hai, kyunki dono operations end par ho rahe hain.
Summary: Array or Arraylist me operation last se karte hai taki Time and space complexity acha rhe.
 */

//one based indexing means: if a =1 so it talking about 1st element(means 0th index), a=8 means 8th element(means 7th index).
