/* Approach1: Queue + Index  [Pattern: Sliding Window + Queue]       [TC:O(N), As:O(N)]

## Meaning of Question?
- Hame ek array arr[] aur window size k diya hai.
- Har window mein first negative integer find karna hai.
- Agar kisi window mein negative number nahi hai, toh 0 return karna hai.

Example: arr = [12, -1, -7, 8, -15, 30, 16, 28]         k = 3
Windows:
[12, -1, -7]  → -1
[-1, -7, 8]   → -1
[-7, 8, -15]  → -7
[8, -15, 30]  → -15
[-15, 30, 16] → -15
[30, 16, 28]  → 0

Output: [-1, -1, -7, -15, -15, 0]


## Code Explanation
Ham Queue mein negative numbers store nahi kar rahe ho, balki unke indexes store kar rahe ho.
if(arr[i] < 0) q.add(i);

Example:
arr = [12, -1, -7, 8, -15, 30, 16, 28]
Index =  0   1   2  3    4   5   6   7

Queue:
Front → [1, 2, 4] ← Rear

Yaani negative elements ke indexes Queue mein hain.


## Visual dry run
Input: arr = [12, -1, -7, 8, -15, 30, 16, 28]       k = 3
Negative indexes = [1, 2, 4]
Window range: i to i+k-1

i	    Window	            Queue (after removal)	    Answer
0	    [12, -1, -7]	    [1, 2, 4]	                -1
1	    [-1, -7, 8]	        [1, 2, 4]	                -1
2	    [-7, 8, -15]	    [2, 4]	                    -7
3	    [8, -15, 30]	    [4]	                        -15
4	    [-15, 30, 16]	    [4]	                        -15
5	    [30, 16, 28]	    []	                         0

Final Answer: [-1, -1, -7, -15, -15, 0]


## Important conditions explained
Condition 1: while (!q.isEmpty() && q.peek() < i)
Agar negative element ka index current window ke starting index i se chhota hai, toh woh current window ke bahar hai. Isliye remove kar do.
Example:
    Current window = [2, 3, 4]
    Queue = [1, 2, 4]

    Index 1 < 2 → Remove 1
    Queue = [2, 4]


Condition 2: q.peek() <= i + k - 1
Check karta hai ki Queue ka first negative index current window ke ending index ke andar hai ya nahi.
Agar condition true hai, toh wahi first negative element hoga.


## Complexity Analysis
Let N = array length.

Operation	                Complexity
Store negative indexes	    O(N)
Process all windows	        O(N)
Total Time	                O(N)
Auxiliary Space	            O(N)


## Why O(N)?
Har negative index Queue mein maximum ek baar insert aur ek baar remove hota hai. Isliye nested while loop hone ke baad bhi total processing O(N) hai.


### Interview Notes
- Pattern: Sliding Window + Queue
- Data Structure: Queue
- Queue stores: Negative elements' indexes.
- Why indexes? Window ke bahar ke elements identify karne ke liye.
- TC: O(N)
- SC: O(N)

Ek important observation: 1st Approach pehle poore array ke negative indexes store karta hai. Ek alternative approach(2nd approach) mein sirf current window ke negative indexes maintain kar sakte hain. Dono ka time complexity O(N) hai.
 */


package Queues;
import java.util.*;

public class FirstNegativeInteger {
    // Approach1: Queue + Index  [Pattern: Sliding Window + Queue]       [TC:O(N), As:O(N)]
    static List<Integer> firstNegInt(int arr[], int k) {
        List<Integer> ans = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        int n = arr.length;

        for(int i=0; i<n; i++){                                         // Step 1: Store indexes of all negative elements
            if(arr[i]<0) q.add(i);
        }
        for(int i=0;i<n-k+1;i++){                                       // Step 2: Traverse all windows of size k
            //Now, window is from i to i+k-1
            while(q.size()>0 && q.peek()<i) q.remove();                 // Remove negative indexes that are outside the current window
            if(q.size()>0 && q.peek()<=i+k-1) ans.add(arr[q.peek()]);   // Check if the first negative index belongs to current window
            else ans.add(0);                                            // No negative element in current window
        }
        return ans;
    }


    //Approach2 (Optimized): Sliding Window + Queue         [TC:O(N), As:O(N)]
    //Note: Is approach mein hum poore array ke negative indexes pehle store nahi karte. Hum array traverse karte hue current window ke negative indexes maintain karte hain.
//    static List<Integer> firstNegInt(int arr[], int k) {
//        List<Integer> ans = new ArrayList<>();
//        Queue<Integer> q = new LinkedList<>();
//        int n = arr.length;
//
//        for (int i = 0; i < n; i++) {
//            if (arr[i] < 0) q.add(i);                                   // Store index of negative elements
//            if (i >= k - 1) {                                           // Remove indexes outside the current window
//                while (!q.isEmpty() && q.peek() <= i - k) q.remove();
//                if (!q.isEmpty()) ans.add(arr[q.peek()]);               // Add first negative element of current window
//                else ans.add(0);
//            }
//        }
//        return ans;
//    }
}
