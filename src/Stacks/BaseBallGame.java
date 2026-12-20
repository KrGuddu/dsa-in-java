/* Approach: Stack – Simulation     [TC: O(n), SC:O(n)]

## Que Meaning:
Tumhe ek game ke scores maintain karne hain. Har operation ke according score add, cancel, ya calculate karna hai. Game khatam hone ke baad jitne valid scores bache hain, unka total return karna hai.
Important: "C", "D" aur "+" operations hamesha previous valid scores par kaam karte hain, cancelled scores par nahi.
Isi wajah se is question mein Stack (LIFO) use kiya gaya hai.


## Main Logic / Solution Steps – Stack
1. Create an empty Stack to store valid scores.
2. Traverse the given array of operations.
3. Check each operation:
   - Integer: Convert string into integer and push into Stack.
   - "C": Remove the last score using pop().
   - "D": Double the last score using peek() * 2 and push the result.
   - "+": Get the last two scores, calculate their sum, and push the sum while retaining both previous scores.
4. After processing all operations, pop all elements and calculate their total sum.
5. Return the final sum.


## Explanations:-
C = Cancel → Remove the previous score.
D = Double → Add 2 × previous score.
+ = Sum → Add the previous two scores.

Given: ["5", "-2", "4", "C", "D", "9", "+", "+"]
Example:
5   → [5]
-2  → [5, -2]
4   → [5, -2, 4]
C   → remove 4 → [5, -2]
D   → 2 × (-2) = -4 → [5, -2, -4]
9   → [5, -2, -4, 9]
+   → -4 + 9 = 5 → [5, -2, -4, 9, 5]
+   → 9 + 5 = 14 → [5, -2, -4, 9, 5, 14]

So the final sum is:
5 + (-2) + (-4) + 9 + 5 + 14 = 27


## Complexity Analysis
Let n = length of arr.
- Time Complexity: O(n) — Each operation takes O(1), and final summation takes O(n).
- Space Complexity: O(n) — Stack can store up to n scores.


## One small improvement: You can use an enhanced for loop instead of a traditional for loop (for Traversing on Array):
for(String s : arr) {
    // operations
}

 */


package Stacks;
import java.util.Stack;

public class BaseBallGame {
    public int calPoints(String[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < n; i++) {                                // Traverse the array   [Also use this(Best):   for(String s : arr)     =>Ye array par traverse karke ek ek array element ko nikalkar string ke under automatically store kar dege]
            String s = arr[i];

            if(s.equals("C")) st.pop();                             // Remove the previous (last valid) score.  [Means: if String is equal to C then, Remove the previous score.]
            else if(s.equals("D")) st.push(2 * st.peek());     // Push double of the previous score. [Means: if String is equal to D then, Add 2 × previous score.]
            else if(s.equals("+")) {                                // Add the previous two scores. [Means: if String is equal to plus(+) then,  Add the previous two scores.]
                int top = st.pop();                                 // Step 1: Remove the top score and store it in 'top'. // 2nd top value access karne ke liye pehle top value ko remove karna padega.    [Means: stack ki last value ko nikal kar top variable me store kar denge.  //Yaha par peek ka use kar skte hai but 2nd top nikalne ke liye 1st top ko hatana hi parega. Isliye peek() ki jagah pop() ka use kar rhe hai.]
                int secondTop = st.peek();                          // Step 2: Get the second-last score. // peek() sirf top value ko access karta hai, remove nahi karta.  [Means: stack ki 2nd last value ko secondTop variable me store kar lenege.      //peek sirf value dekhta hai(or, value copy karta hai) remove nhi karta hai.]
                int sum = top + secondTop;                          // Step 3: Add the previous two scores.
                st.push(top);                                       // Step 4: Push back the temporarily removed score.
                st.push(sum);                                       // Step 5: Push the sum of the previous two scores.
            }
            else st.push(Integer.parseInt(s));                      // Convert the string into an integer and push it. // Example: "5" -> 5
        }
        // Calculate the sum of all valid scores.
        int sum = 0;
        while(st.size() > 0) {          // Jabtak stack ki size zero se bada hai tabtak stack elements sum me add karte raho
            sum += st.pop();            // Remove each score from the stack and add it to sum. // pop() is used because we need to remove and process every element. // peek() would only access the top element without removing it.
        }
        return sum;                     // Return the total score.
    }
}
