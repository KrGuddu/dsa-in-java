/* ## Approach: Monotonic Decreasing Stack + Right-to-Left Traversal.          [TC: O(N), AS: O(N)]

## Question kya kehna chahta hai?
Tumhe ek queue mein kuch log khade diye gaye hain. Har person ki height arr[i] mein stored hai.
Tumhe har person ke liye count karna hai ki woh apne right side mein khade kitne logon ko dekh sakta hai.

Visibility ka rule
1. Person apne right side mein khade logon ko dekh sakta hai.
2. Agar beech mein koi person usse taller ya equal height ka hai, toh uske peeche wale log nahi dikhte.
3. Jo pehla taller person hai, woh khud visible hota hai.

Yaad rakho: Kisi person ko tabhi dekh sakte ho jab uske aur tumhare beech koi aisa person na ho jiski height tumhari height se greater ya equal ho.
Isliye height 6 wala person sirf height 8 ko dekh sakta hai.


Example
arr = [10, 6, 8, 5, 11, 9]


QUEUE — LEFT TO RIGHT
       10,         6,          8,          5,          11,         9
    Person 0    Person 1    Person 2    Person 3    Person 4    Person 5


Person-wise calculation:
Person height	        Right side visible people	        Count
10	                    6, 8, 11	                        3
6	                    8	                                1
8	                    5, 11	                            2
5	                    11	                                1
11	                    9	                                1
9	                    Nobody	                            0

Final Output: [3, 1, 2, 1, 1, 0]


Simple language mein
Tumhe har person ke liye batana hai:

"Mere right side mein kitne log mujhe directly dikh rahe hain, bina kisi taller/equal person ke peeche chhupe hue?"
Yahi count return karna hai ans[] array mein.
 */


/*
### Solution Approach
- Traverse the array from right to left.
- Use a stack to store heights of people standing on the right.
- Pop all people whose height is less than or equal to the current person's height. These people are visible to the current person.
- If the stack is still non-empty, the top person is also visible because they are taller than the current person.
- Push the current person's height into the stack.


### Dry Run
Input: arr = [10, 6, 8, 5, 11, 9]

RIGHT-TO-LEFT STACK PROCESSING
i	    Current	    Stack before	Popped	    Remaining top	    Count
4	    11	        [9]	            9	        Empty	            1
3	    5	        [11]	        None	    11	                1
2	    8	        [11, 5]	        5	        11	                2
1	    6	        [11, 8]	        None	    8	                1
0	    10	        [11, 8, 6]	    8, 6	    11	                3

Stack shown bottom → top.

Output: [3, 1, 2, 1, 1, 0]


# Why is if(st.size()>0) count++; VERY IMPORTANT?
Consider: arr = [10, 6, 8]
For person with height 10:
1. Person 6 is visible → pop, count = 1.
2. Person 8 is visible → pop, count = 2.
3. Stack is empty, so no additional person is visible.

Now consider:
arr = [6, 8, 10]
For person with height 6:
1. Person 8 is visible → stack top is 8, count = 1.
2. Person 10 is hidden behind 8? Actually, 10 is taller than 6, but 8 blocks the view.
The remaining stack top is the first taller person, so it must be counted exactly once.

Remember: Every popped person is visible, and if the stack remains non-empty, its top person is also visible.


## Important Example:
arr = [10, 6, 8, 5, 11, 9]

Height 6 wala person right side mein:
- 8 visible: Directly saamne hai.
- 5 visible nahi: 8 uske view ko block kar raha hai.
- 11 visible nahi: 8 bhi 6 se taller hai, isliye 11 ko nahi dekh sakta.
- 9 visible nahi: 11 bhi visible nahi hai.

Correct count = 1
ans[1] = 1;

Yaad rakho: Kisi person ko tabhi dekh sakte ho jab uske aur tumhare beech koi aisa person na ho jiski height tumhari height se greater ya equal ho.
Isliye height 6 wala person sirf height 8 ko dekh sakta hai.


## Complexity Analysis
Complexity	        Our code
Time	            O(N)
Auxiliary Space	    O(N)
Answer array	    O(N)


# Why O(N) time?
Although there is a while loop inside the for loop, every element is pushed exactly once and popped at most once.
Therefore, total stack operations are O(N).


## Interview Notes
- Pattern: Monotonic Decreasing Stack
- Traversal: Right to Left
- Stack stores: Heights
- Pop condition: st.peek() <= arr[i]
- Popped elements: Visible people
- Remaining stack top: First taller visible person
- TC: O(N)
- AS: O(N)
 */


package Stacks;
import java.util.Stack;

public class VisiblePeopleInQueue {
    public int[] canSeePersonsCount(int[] arr) {                  //heights ki jagah par arr liya
        int n = arr.length;
        int[] ans = new int[n];

        Stack<Integer> st = new Stack<>();
        st.push(arr[n-1]);                                        // Last person cannot see anyone.
        ans[n-1] = 0;

        for(int i=n-2; i>=0; i--) {
            int count = 0;
            while(st.size()>0 && st.peek()<=arr[i]) {            // Remove all shorter or equal-height people. Every popped person is visible to the current person.     //arr[i] → Current person.  st.peek() → Current person ke right side ka nearest remaining person.
                count++;
                st.pop();
            }
            if(st.size()>0) count++;  //Very IMPORTANT line      // The remaining top person is taller and also visible.
            ans[i] = count;
            st.push(arr[i]);                                     // Add the current person's height to the stack.
        }
        return ans;
    }
}
