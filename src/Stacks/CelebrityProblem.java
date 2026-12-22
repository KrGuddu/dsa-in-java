/*
## Hints
- janta ho to 1
- nhi janta ho to 0
- agar a b ko janta hai to a celebrity nhi ho skta hai but b ho skta hai
- agar b a ko janta hai to b celebrity nhi ho skta hai but a ho skta hai
- agar a b ko nhi janta hai to a celebrity ho skta hai but b nhi ho skta hai
- agar b a ko nhi janta hai to b celebrity ho skta hai but a nhi ho skta hai.


## Meaning of problem?
A celebrity is a person who satisfies both conditions:
1. Celebrity kisi ko know nahi karta. (Their entire row must contain 0, excluding diagonal.)
2. Everyone knows the celebrity. (Their entire column must contain 1, excluding diagonal.)


## Mistake in our previous code
We are using:
    boolean aFlag = true, bFlag = true;
    if(arr[a][b]==1) aFlag = false;
    else bFlag = false;
    if(arr[b][a]==1) bFlag = false;
    else aFlag = false;

Problem: We are treating both flags as independent candidate validations, but our conditions are unnecessarily complicated and can eliminate both candidates [Means: itne sare condition(bar-bar) check karne ki jarurat nhi hai, ek hi condition se ho jayega].

Correct elimination logic:
- If arr[a][b] == 1, then a cannot be celebrity.
- Otherwise, b cannot be celebrity.
We don't need to check both directions separately.


### Dry Run
Example:
arr = {
    {0, 1, 0},      row0 means person0
    {0, 0, 0},      row1 means person1
    {0, 1, 0}       row2 means person2
};

Ans: Person 1 is the celebrity.


Explanations:
Initial Stack (Bottom → Top)
    | 2 |
    | 1 |
    | 0 |
    -----

Step 1:
    a = 2;
    b = 1;

    arr[2][1] == 1
    Person 2 knows person 1, so person 2 cannot be celebrity.

    So, Push 1.     [Means: person2 ko stack se hatao and person1 ko push karo. chuki compare kane ke liye 1 and 2 dono ko pop kiya tha to fir se 2 ko pop kane ki jarurat nhi hai bas pop ho chuke 1 ko push kar do]
        | 1 |
        | 0 |
        -----


Step 2:
    a = 1;
    b = 0;


    arr[1][0] == 0
    Person 1 doesn't know person 0, so person 0 cannot be celebrity.

    Push 1.
    | 1 |
    -----

Now only one candidate remains: 1.      [Ab stack par sirf eke hi candidate hai jo ki celebrity ho skte hai to isse verify karo ki ye sach me celebrity hai ya nhi hai. Iske liye iske row and column me ek bar traverse kar ke aa jayege agar person1 kisi ko nhi janta hai aur savi log person1 ko janta hai to person1 celebrity hai.]

Verification:
- Row 1 = {0, 0, 0} → knows nobody.
- Column 1 = {1, 0, 1} → everyone else knows person 1.
Answer = 1


## Complexity Analysis
Operation	                Complexity
Push all elements	        O(N)
Candidate elimination	    O(N)
Candidate verification	    O(N)
Total Time	                O(N)
Auxiliary Space	            O(N)


## For Notes
1. Approach name: Stack-based Candidate Elimination.
2. Core concept: Two people compare karte hain, aur har comparison mein ek person definitely celebrity nahi ho sakta.
3. Remember:
    if(arr[a][b] == 1) st.push(b);  // a eliminated
    else st.push(a);                // b eliminated


Your original aFlag and bFlag logic is not needed. One comparison is sufficient to eliminate exactly one candidate.
 */

package Stacks;
import java.util.Stack;

public class CelebrityProblem {
    //Approach: Stack + Candidate Elimination using Boolean Flags + Verification.       [TC:O(N), AS: O(N) — Stack]
    //Error In this code: Elimination logic has a bug. It can eliminate both candidates when arr[a][b] and arr[b][a] are both 1. Therefore, the code is not correct for all test cases.
//    public int celebrity(int arr[][]) {     //mai yaha par, mat ki jagah arr ka use kar rha hu
//        int n = arr.length;
//        Stack<Integer> st = new Stack<>();
//        for(int i=0;i<n;i++) st.push(i);
//
//        while(st.size()>1){
//            int a = st.pop();
//            int b = st.pop();
//            boolean aFlag = true, bFlag = true;
//
//            if(arr[a][b]==1){           //agar a, b ko janta hai to a celebrity nhi ho skta hai but b ho skta hai
//                aFlag = false;
//            }
//            else{ //arr[a][b]==0        //agar a b ko nhi janta hai to a celebrity ho skta hai but b nhi ho skta hai
//                bFlag = false;
//            }
//
//            if(arr[b][a]==1){           //agar b a ko janta hai to b celebrity nhi ho skta hai but a ho skta hai
//                bFlag = false;
//            }
//            else{ //arr[b][a]==0        //agar b a ko nhi janta hai to b celebrity ho skta hai but a nhi ho skta hai.
//                aFlag = false;
//            }
//
//            if(aFlag) st.push(a);
//            if(bFlag) st.push(b);
//        }
//
//        if(st.size()==0) return -1;
//        int celeb = st.pop();
//        for(int j=0;j<n;j++){
//            if(j==celeb) continue;
//            if(arr[celeb][j]==1) return -1;
//        }
//        for(int i=0;i<n;i++){
//            if(i==celeb) continue;
//            if(arr[i][celeb]==0) return -1;
//        }
//        return celeb;
//    }


    //Correct Approach: Stack + Candidate Elimination (Pairwise Comparison) + Verification.         [TC:O(N), AS: O(N) — Stack]
    public int celebrity(int arr[][]) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < n; i++) st.push(i);  // Push all people into the stack.

        while(st.size() > 1) {                  // Eliminate non-celebrity candidates.
            int a = st.pop();
            int b = st.pop();
            if(arr[a][b] == 1) st.push(b);      // If a knows b, a cannot be celebrity. Otherwise, b cannot be celebrity.
            else st.push(a);
        }
        if(st.size() == 0) return -1;           // No candidate found.
        int celeb = st.pop();                   //[Ab stack par sirf eke hi candidate hai jo ki celebrity ho skte hai to isse verify karo ki ye sach me celebrity hai ya nhi hai. Iske liye iske row and column me ek bar traverse kar ke aa jayege agar person1 kisi ko nhi janta hai aur savi log person1 ko janta hai to person1 celebrity hai.]

        for(int j = 0; j < n; j++) {            // Verify that celebrity knows nobody.
            if(j == celeb) continue;
            if(arr[celeb][j] == 1) return -1;
        }
        for(int i = 0; i < n; i++) {            // Verify that everyone knows celebrity.
            if(i == celeb) continue;
            if(arr[i][celeb] == 0) return -1;
        }
        return celeb;
    }
}



//Notes: Both intend to use Stack-based Candidate Elimination, but the corrected approach eliminates exactly one candidate in every comparison.