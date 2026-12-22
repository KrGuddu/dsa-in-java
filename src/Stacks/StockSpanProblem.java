/* Approach: Monotonic Decreasing Stack + Previous Greater Element (PGE) + Index-based Stack.       [TC: O(N), AS: O(N) =>Each index is pushed once and popped at most once.]
Note: Isme stack ke andar stock prices nahi, balki unke indices store ho rahe hain. [Means: Stack mein hum arr[i] nahi, i push kar rahe hain, kyunki humein previous greater element ki value ke saath uska index bhi chahiye, taaki span calculate kar sakein.]

### Problem kya keh raha hai?
Har day ke liye stock ka Span calculate karna hai.
Span = Current day se peeche consecutive days ki total count, jahan stock price current day ke price se less than or equal to ho.
Counting current day se bhi start hoti hai.

[ In Simple words,
  Meaning of que: Aaj(current day) ka stock price pichle kitne dino ki stock price se jada rha hai.
  Ex: [100, 80, 60, 70, 60, 75, 85]
  => Isme agar aaj ki stock price 70 assume kare to pichle 3-days(2-days + current day) ki stock price se jada/high rha hai.
  Similarly, 100 ka 1day (khud ka din), 80 ka 1 day, 60 ka 1day, 70 ka 2 days, 60 ka 1 day, 75 ka 4 days, 85 ka 6 days

  Ex: [100, 80, 60, 70, 60, 100, 85] =>agar aaj ka stock price 100(5th index bala) hai to ans 6 and 5 dono ho skte hai. 6 tab honge jab question equal stock price ko calculate karne ka allow kar rhi ho. And 5 tab jab allow nhi kar rhi ho.

  Span/Difference = Current index (aaj ki stock price ka index) - Previous Greater Index(pichle higher stock price ka index)
]


Example:
arr = [100, 80, 60, 70, 60, 75, 85]
Expected output: [1, 1, 1, 2, 1, 4, 6]

Example: Day 6 par price 75 hai.

Peeche dekho:
Day:    2   3   4   5   6
Price:  60  70  60  75  85
                    ^
                 Current


75 se pehle consecutive prices 60, 70, 60 hain, jo 75 se smaller hain.
Current day ko include karke: Span = 4


### Solution Steps
1. Create a span[] array and initialize the first day's span as 1.
2. Create a Stack and push the first element's index (0).
3. Traverse the array from Left to Right, starting from index 1.
4. Pop indices whose stock prices are smaller than or equal to the current price (arr[st.peek()] <= arr[i]).
5. If the stack is empty, calculate span as i + 1.
6. Otherwise, calculate span as i - st.peek().
7. Push the current index into the stack.
8. Convert span[] into an ArrayList and return it.

#** Ek line mein poora traversal logic: Current price se chhoti/equal previous prices remove karo → nearest greater price ka index find karo → usse span calculate karo → current index push karo.


### Important Point [Previous Greater Element vs Stock Span]:
- PGE mein previous greater element ki value return karte hain.
- Stock Span mein previous greater element ka index use karke distance calculate karte hain.
Yahi dono problems ka main difference hai.


## Interview Notes
Pattern: Monotonic Decreasing Stack
Traversal: Left to Right
Stack stores: Indices (not values)
Pop condition: arr[st.peek()] <= arr[i]
Previous Greater Element: st.peek()
Span formula: i - st.peek()
If stack empty: i + 1
TC: O(N), SC: O(N)

*/


/* Dry Run
Input: arr = [100, 80, 60, 70, 60, 75, 85]

Stack mein indices store honge.
Initially:
span = [1, _, _, _, _, _, _]
Stack = [0]


Step 1: i = 1, arr[i] = 80
    Stack top = 0
    arr[0] = 100

    100 <= 80 → false

    span[1] = 1 - 0 = 1
    Push index 1

    Stack = [0, 1]
    span  = [1, 1, _, _, _, _, _]


Step 2: i = 2, arr[i] = 60
    arr[1] = 80

    80 <= 60 → false

    span[2] = 2 - 1 = 1
    Push index 2

    Stack = [0, 1, 2]
    span  = [1, 1, 1, _, _, _, _]


Step 3: i = 3, arr[i] = 70
    Stack top = 2
    arr[2] = 60

    60 <= 70 → true → pop index 2

    Stack top = 1
    arr[1] = 80

    80 <= 70 → false

    span[3] = 3 - 1 = 2
    Push index 3

    Stack = [0, 1, 3]
    span  = [1, 1, 1, 2, _, _, _]


Step 4: i = 4, arr[i] = 60
    arr[3] = 70

    70 <= 60 → false

    span[4] = 4 - 3 = 1
    Push index 4

    Stack = [0, 1, 3, 4]
    span  = [1, 1, 1, 2, 1, _, _]


Step 5: i = 5, arr[i] = 75
    Stack top = 4
    arr[4] = 60

    60 <= 75 → true → pop 4

    Stack top = 3
    arr[3] = 70

    70 <= 75 → true → pop 3

    Stack top = 1
    arr[1] = 80

    80 <= 75 → false

    span[5] = 5 - 1 = 4
    Push index 5

    Stack = [0, 1, 5]
    span  = [1, 1, 1, 2, 1, 4, _]


Step 6: i = 6, arr[i] = 85
    Stack top = 5
    arr[5] = 75

    75 <= 85 → true → pop 5

    Stack top = 1
    arr[1] = 80

    80 <= 85 → true → pop 1

    Stack top = 0
    arr[0] = 100

    100 <= 85 → false

    span[6] = 6 - 0 = 6
    Push index 6

    Stack = [0, 6]
    span  = [1, 1, 1, 2, 1, 4, 6]


Final Output: [1, 1, 1, 2, 1, 4, 6]


## Sabse important: span[i] = i - st.peek()
Is formula ko samjho.

st.peek() = Previous Greater Element ka index.
i = Current day ka index.

Therefore:
span[i] = currentIndex - previousGreaterIndex;


Example:
Index:  0    1    2    3    4    5
Price:  100  80   60   70   60   75

Current index = 5
Previous greater index = 1

Span = 5 - 1 = 4


## Why i - (-1)?
Jab stack empty ho jata hai, iska matlab current price se greater koi previous price nahi mila.
Example:
arr = [10, 20, 30]

For index 2:
30 ke previous mein koi greater element nahi hai.
span[2] = 2 - (-1)
        = 3

Isliye hamare code mein:
if(st.size() == 0) span[i] = i - (-1);      =>Isko simply span[i] = i + 1 bhi likh sakte ho.

 */


/* Code Explanations:
Stock Span ke traversal loop mein hum har day ka span calculate kar rahe hain. Iske liye humein current day se peeche jaana hai aur find karna hai ki usse pehle nearest greater stock price kis day par thi.

Pehle ye samjho ki loop ki har line kya kaam kar rahi hai.
1. Traversal loop ka main purpose
for(int i = 1; i < n; i++)
- i = current day ka index.
- arr[i] = current day ka stock price.
- st = previous greater price ka index find karne mein help karta hai.

Har iteration mein 3 kaam karne hain:
1. Current price se chhoti ya equal previous prices ko remove karna.
2. Nearest previous greater price ka index find karke span calculate karna.
3. Current index ko stack mein store karna, taaki next day ke liye use ho sake.

2. Har line ka actual purpose
Step 1: Smaller or equal prices ko remove karo
while(st.size() > 0 && arr[st.peek()] <= arr[i]) st.pop();

Ye kyun kar rahe hain?
Current price se chhoti ya equal prices span mein count hongi. Isliye unhe previous greater element ke candidates se remove karna hai.

Example:
Index:  0    1    2    3
Price:  100  80   60   70

Current price = 70
Stack:
[0, 1, 2]
         ↑
        TOP


Check:
arr[2] <= arr[3]
60 <= 70  → true


So, index 2 pop hoga.

Ab:
Stack = [0, 1]
           ↑
          TOP


Next check:
arr[1] <= arr[3]
80 <= 70 → false


Ab loop stop ho jayega.

Result: Index 1 par price 80 hai, jo current price 70 se greater hai. Ye nearest previous greater element hai.
Step 2: Stack empty hai ya nahi check karo
if(st.size() == 0) span[i] = i - (-1);

Ye kyun kar rahe hain?
Agar stack empty ho gaya, iska matlab current price se greater koi previous price exist nahi karta.
Toh current day se first day tak sabhi prices span mein count hongi.

Example:
Index:  0    1    2
Price:  10   20   30

Current price = 30
Previous prices 10 aur 20 dono pop ho jayengi.
Stack = []

So:
span[2] = 2 - (-1);
        = 3;


Yahan -1 imaginary index hai, jo array ke first index se pehle represent karta hai.
Step 3: Stack empty nahi hai toh
else span[i] = i - st.peek();

Ye kyun kar rahe hain?
Stack ke top par nearest previous greater element ka index available hai.

Example:
Index:  0    1    2    3
Price:  100  80   60   70


Current index = 3

Previous greater index = 1
span[3] = 3 - 1;
        = 2;


Matlab current day aur usse previous day (index 2) dono span mein count honge.
Step 4: Current index ko push karo
st.push(i);

Ye kyun kar rahe hain?
Current price future days ke liye previous price ban jayega.
Isliye uska index stack mein push karna zaroori hai.

Example:
Current index = 3
Current price = 70

Stack = [0, 1]

Push karne ke baad:
Stack = [0, 1, 3]


Ab next day ke liye 70 bhi previous greater element ka candidate ho sakta hai.

## Traversal ka complete purpose
Code	                        Kya kar rahe hain?	                        Kyun kar rahe hain?
while(...) st.pop()	            Smaller/equal prices remove	                Nearest greater price find karne ke liye
st.size() == 0	                Stack empty check	                        Koi previous greater price nahi mila
span[i] = i + 1	                First day se current day tak count	        Saare previous prices smaller/equal hain
span[i] = i - st.peek()	        Index ka difference	                        Previous greater price ke baad kitne days hain
st.push(i)	                    Current index push	                        Future days ke liye current price save karna

 */


package Stacks;
import java.util.ArrayList;
import java.util.Stack;

public class StockSpanProblem {
    //With Pair Class: It stores stock price and its index.
    //Approach: Monotonic Decreasing Stack + Previous Greater Element (PGE) + Index-based Stack.       [TC: O(N), AS: O(N)]
    public class Pair {
        int val;
        int idx;

        Pair(int val, int idx) {
            this.val = val;         // Store stock price.
            this.idx = idx;         // Store index of stock price.
        }
    }
    public ArrayList<Integer> calculateSpan(int[] arr) {
        int n = arr.length;
        int[] span = new int[n];                                            // Stores the span of each day.
        span[0] = 1;                                                        // First day ka span always 1 hota hai.

        Stack<Pair> st = new Stack<>();                                     // Stack stores Pair (value + index).
        st.push(new Pair(arr[0], 0));                                       // Push first day's price and index into stack.     //Also we can write here ==> Pair p=new Pair(arr[0],0); st.push(pair);

        for (int i = 1; i < n; i++) {                                       // Traverse array from Left to Right.
            while (st.size() > 0 && st.peek().val <= arr[i]) st.pop();      // Step 1: Remove all previous prices that are smaller than or equal to current price. These prices cannot be Previous Greater Elements.
            if (st.size()==0) span[i] = i-(-1);  //or use, span[i]=i+1      // Step 2: If stack is empty, no previous greater price exists. So, span includes all days from index 0 to i.
            else span[i] = i - st.peek().idx;                               // Step 3: Stack top contains the nearest previous greater price. Calculate span using its index.
            st.push(new Pair(arr[i], i));                                   // Step 4: Push current price and its index. They may be useful for future days.
        }
        ArrayList<Integer> ans = new ArrayList<>();                         // Convert int[] into ArrayList<Integer>.
        for (int i = 0; i < n; i++) {
            ans.add(span[i]);
        }
        return ans;
    }


    //Or, Without pair class        =>Best
    //Approach: Monotonic Decreasing Stack + Previous Greater Element (PGE) + Index-based Stack.       [TC: O(N), AS: O(N) =>Each index is pushed once and popped at most once.]
//    public ArrayList<Integer> calculateSpan(int[] arr) {
//        int n = arr.length;
//        int[] span = new int[n];                                            // Stores the span of each day.
//
//        span[0] = 1;                                                        // First day ka span always 1 hota hai.
//
//        Stack<Integer> st = new Stack<>();
//        st.push(0);                                                    // Store index of first day.
//
//        for (int i=1; i<n; i++) {                                           // Traverse array from Left to Right. Har iteration mein current day ka span calculate karenge.
//            while (st.size() > 0 && arr[st.peek()] <= arr[i]) st.pop();     // Step 1: Current price se smaller or equal previous prices ko stack se remove karo. Ye prices current day ke span mein count hongi, isliye ye previous greater element nahi ho sakti.
//            if (st.size()==0) span[i] = i-(-1);   //or use, span[i]=i+1     // Step 2: Agar stack empty hai, toh current price se greater koi previous price nahi mila. Isliye first day se current day tak sab count honge.
//            else span[i] = i - st.peek();                                   // Step 3: Agar stack empty nahi hai, toh stack top par nearest previous greater element ka index hai.  // Span = Current index - Previous Greater Index
//            st.push(i);                                                     // Step 4: Current day's index ko stack mein push karo, taaki future days ke liye use kar sakein.
//        }
//
//        ArrayList<Integer> ans = new ArrayList<>();                         // Convert int[] into ArrayList<Integer>.
//        for (int i = 0; i < n; i++) {
//            ans.add(span[i]);
//        }
//        return ans;
//    }
}



/* Dono codes mein difference
    Feature	            First Code (Without Pair)	        Second Code (With Pair)
    Stack	            Stack<Integer>	                    Stack<Pair>
    Stores	            Only index	                        Value + index
    Price access	    arr[st.peek()]	                    st.peek().val
    Index access	    st.peek()	                        st.peek().idx
    Extra class	        Not required	                    Pair class required
    Space	            O(N)	                            O(N)


# Comparison
Without Pair:  while (st.size() > 0 && arr[st.peek()] <= arr[i]) st.pop();     => Yahan st.peek() index return karta hai, isliye arr[st.peek()] se price access karte hain.
               Without Pair: span[i] = i - st.peek();
With Pair:     while (st.size() > 0 && st.peek().val <= arr[i]) st.pop();      => Yahan st.peek().val directly price deta hai.
               With Pair:    span[i] = i - st.peek().idx;

Dono same calculation kar rahe hain.

## Kaunsa best hai?
My recommendation: First Code
Without Pair wala code better hai for this particular problem.

Reasons:
1. Humein sirf previous greater element ka index chahiye.
2. Price already arr[] mein available hai.
3. Extra Pair class banane ki zaroorat nahi.
4. Code short aur easy to understand hai.
5. Unnecessary Pair objects create nahi karne padte.

Pair kab use karna chahiye?
Jab stack mein multiple associated values maintain karni hon, jaise:
- Value + Index
- Height + Index
- Frequency + Element

Pair useful hota hai.

Interview tip: Stock Span mein index-based stack use karna standard aur clean approach hai. Pair approach bhi valid hai, lekin is problem mein necessary nahi hai.
 */