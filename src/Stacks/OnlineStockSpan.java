/* Approach: Monotonic Decreasing Stack + Previous Greater Element + Price-Span Pair     [TC:O(N), SC:O(N)]
Note: Isme stack mein {price, span} store karenge.
Note: GFG solution directly LC 901 mein use nahi kar sakte, kyunki LC 901 mein prices ek-ek karke next(price) method ke through aati hain.

### Problem mein kya karna hai?
Har baar next(price) call hone par current stock price ka span return karna hai.
Example:
next(100) → 1
next(80)  → 1
next(60)  → 1
next(70)  → 2
next(60)  → 1
next(75)  → 4
next(85)  → 6

Output: [1, 1, 1, 2, 1, 4, 6]


## Solution Steps
1. Create a Stack to store {price, span} pairs.
2. Whenever next(price) is called, initialize span = 1.
3. Check whether the stack top price is smaller than or equal to the current price.
4. If yes, pop that pair and add its stored span to the current span.
5. Repeat until the stack is empty or the top price is greater than the current price.
6. Push {price, span} into the stack.
7. Return the calculated span.


### Dry Run
Input prices: [100, 80, 60, 70, 60, 75, 85]

Price	Pop operation	    Calculated span	    Stack (bottom → top)
100	    None	            1	                [100,1]
80	    None	            1	                [100,1] [80,1]
60	    None	            1	                [100,1] [80,1] [60,1]
70	    Pop 60	            2	                [100,1] [80,1] [70,2]
60	    None	            1	                [100,1] [80,1] [70,2] [60,1]
75	    Pop 60, 70	        4	                [100,1] [80,1] [75,4]
85	    Pop 75, 80	        6	                [100,1] [85,6]


Understand the important part:
When next(75) comes:
    Stack:
    [100, 1]
    [80,  1]
    [70,  2]
    [60,  1]  ← TOP


First pop: span = 1 + 1 = 2; // Pop [60, 1]
Second pop: span = 2 + 2 = 4; // Pop [70, 2]

Now stack top is [80, 1].
Since 80 > 75, stop.

Push: st.push(new int[]{75, 4});
Final span = 4.


## Why add the stored span instead of simply incrementing by 1?
Because when we pop [70, 2], it already represents two consecutive days (60, 70). Adding its span allows us to count all those days together without visiting them individually.

## GFG vs LC 901 – Difference
Feature	            GFG Stock Span	        LC 901
Processing	        Offline	                Online
Input	            Complete array	        One price at a time
Method	            calculateSpan()	        next(price)
Stack stores	    Index	                Price + Span
Answer	            ArrayList	            int
Traversal	        Left to Right	        Each call processes one price


## Complexity
- Time: O(1) amortized per next() call; O(N) total for N calls.
- Space: O(N) worst case.

## Key difference:
GFG mein previous greater index se span calculate karte hain.
LC 901 mein popped elements ke stored spans add karte hain.

Recommendation: GFG ke liye index-based Stack aur LC 901 ke liye {price, span} Stack use karo. Dono patterns samajhna important hai.
 */


//package Stacks;
//import java.util.Stack;
//
//public class OnlineStockSpan {
//    Stack<int[]> st;                        // Stack stores {stock price, span}.
//
//    public StockSpanner() {
//        st = new Stack<>();
//    }
//    public int next(int price) {            // Calculate span whenever a new price arrives.
//        int span = 1;                       // Current day's span starts from 1.
//        while (st.size() > 0 && st.peek()[0] <= price) {
//            span += st.pop()[1];            // Remove previous prices smaller than or equal to current price and add their spans.
//        }
//        st.push(new int[]{price, span});    // Store current price and its calculated span.
//        return span;
//    }
//}
