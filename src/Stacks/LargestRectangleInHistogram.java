/* Approach/Pattern: Monotonic Stack + Next Smaller Element (NSE) + Previous Smaller Element (PSE)      [TC:O(N), AS: O(N)]

### Question kya kehna chahta hai?
Tumhe ek histogram diya hai, jisme multiple bars hain. Har bar ki width 1 hai, lekin height different ho sakti hai.
Tumhe histogram ke andar aisa maximum rectangular area find karna hai jo bars ke andar completely fit ho.
Rectangle multiple consecutive bars ko combine karke ban sakta hai.

Example
arr = [2, 1, 5, 6, 2, 3]

                6
                |     |
          5     |     |
          |     |     |
          |     |     |
          |     |     |
    2     |     |     |     3
    |     |     |     |     |
    |     |     |     |     |
    |  1  |     |  2  |     |  1
____|_____|_____|_____|_____|_____

Area = 5 × 2 = 10

Yahan height 5 aur 6 wale consecutive bars ko combine karke:
- Rectangle ki height = 5 (smaller bar ki height)
- Rectangle ki width = 2
- Area = 5 × 2 = 10
So, Maximum Area = 10

Hame isi tarah sabhi possible rectangles mein se maximum area return karna hai.

## Main concept – Har bar ko rectangle ki height maan kar dekho
Sabse important observation:
Har bar arr[i] ko rectangle ki minimum height maan kar uske left aur right mein maximum possible width find karni hai.
Iske liye humein do boundaries chahiye:
1. PSE (Previous Smaller Element): Current bar ke left mein pehla smaller height wala bar.
2. NSE (Next Smaller Element): Current bar ke right mein pehla smaller height wala bar.
In dono boundaries ke beech current bar ki height se rectangle bana sakte hain.


### Formula samjho
Width = NSE[i] - PSE[i] - 1
Area = arr[i] * Width
    Where:
    - arr[i] = Current bar ki height.
    - nse[i] = Right side mein pehle smaller bar ka index.
    - pse[i] = Left side mein pehle smaller bar ka index.
    - -1 = Dono boundary bars ko rectangle mein include nahi karna.

Example: Current bar height 5 hai, uska PSE index 1 aur NSE index 4 hai.
Index:   0   1   2   3   4   5
Height:  2   1   5   6   2   3
              |-------|
              5   6

PSE = 1
NSE = 4

Width = 4 - 1 - 1 = 2
Area  = 5 * 2 = 10


### Tumhare code ka approach
Tumne problem ko 3 parts mein divide kiya hai:
1. Right side se NSE array calculate karna.
2. Left side se PSE array calculate karna.
3. Har bar ka area calculate karke maximum area find karna.

Part 1: NSE (Next Smaller Element)
        Important observations:
        - Traversal right to left hai.
        - Stack mein bar ki height nahi, index store ho raha hai.
        - arr[st.peek()] se stack ke top index ki height access kar rahe ho.
        - >= condition se greater aur equal height wale bars remove ho rahe hain.
        - Stack empty hone par n store karte hain, kyunki right mein koi smaller bar nahi mila.

        NSE dry run:
        arr = [2, 1, 5, 6, 2, 3]

        i	    arr[i]	    Stack before(bottom → top)	    NSE[i]
        5	    3	        []	                            6
        4	    2	        [5]	                            6
        3	    6	        [4]	                            4
        2	    5	        [4, 3]	                        4
        1	    1	        [4, 2]	                        6
        0	    2	        [4, 1]	                        1

        NSE = [1, 6, 4, 4, 6, 6]

Part 2: PSE (Previous Smaller Element)
        Important observations:
        - Traversal left to right hai.
        - Stack mein indices store ho rahe hain.
        - >= condition se greater/equal height wale bars remove karte hain.
        - Stack empty hone par -1 store karte hain, kyunki left mein koi smaller bar nahi mila.

        PSE dry run:
        i	    arr[i]	    Stack before(bottom → top)	    PSE[i]
        0	    2	        []	                            -1
        1	    1	        [0]	                            -1
        2	    5	        [1]	                             1
        3	    6	        [1, 2]	                         2
        4	    2	        [1, 2, 3]	                     1
        5	    3	        [1, 4]	                         4

        PSE = [-1, -1, 1, 2, 1, 4]

Part 3: Maximum Area calculate karna
        Ab har bar ko rectangle ki minimum height maan kar uski maximum width calculate karenge.

        i	    Height	    PSE	    NSE	    Width	    Area
        0	    2	        -1	    1	    1	        2
        1	    1	        -1	    6	    6	        6
        2	    5	        1	    4	    2	        10
        3	    6	        2	    4	    1	        6
        4	    2	        1	    6	    4	        8
        5	    3	        4	    6	    1	        3

Final answer:
return 10;


### Complexity Analysis
Operation	                    Time Complexity
NSE calculation	                O(N)
Clearing stack	                O(N)
PSE calculation	                O(N)
Maximum area calculation	    O(N)
Total	                        O(N)

- TC: O(N)
- AS: O(N) — Stack + NSE array + PSE array.

Although for loop ke andar while loop hai, har index maximum ek baar push aur ek baar pop hota hai. Isliye total complexity O(N) hai.


### Interview Notes
1. Problem Pattern: Monotonic Stack
2. Concepts used
    - NSE + PSE
    - Index-based Stack
    - Right-to-Left + Left-to-Right Traversal

3. Important conditions
    Condition	                    Purpose
    arr[st.peek()] >= arr[i]	    Remove greater/equal bars
    nse[i] = n	                    No smaller bar on right
    pse[i] = -1	                    No smaller bar on left

4. Formula:
    Width = NSE-PSE-1
    Area=Height * Width

5. Complexity
    - TC: O(N)
    - AS: O(N)


One important thing to remember: Is problem mein st ke andar heights nahi, indices store hote hain. Isi wajah se hum arr[st.peek()] use karte hain.
Aur >= use karne ka reason hai ki humein strictly smaller boundary chahiye, equal-height bar boundary nahi ban sakta.
 */


/* Approach: Brute Force        [TC:O(N²), AS: O(1)]
Har bar arr[i] ko rectangle ki minimum height maan lo.

Uske left aur right mein expand karte jao, jab tak koi smaller height wala bar nahi milta.
- Current bar ki height = arr[i]
- Left mein smaller bar milne par ruk jao.
- Right mein smaller bar milne par ruk jao.
- Width calculate karo.
- Area calculate karke maximum update karo.

## Dry Run
Input:
arr = [2, 1, 5, 6, 2, 3]

Har bar ko minimum height maan kar calculate karenge.
i	        Height	    Left boundary	    Right boundary	    Width	    Area
0	        2	        -1	                1	                1	        2
1	        1	        -1	                6	                6	        6
2	        5	         1	                4	                2	        10
3	        6	         2	                4	                1	        6
4	        2	         1	                6	                4	        8
5	        3	         4	                6	                1	        3

Maximum Area = 10

## Brute Force vs Optimized
Comparison	            Brute Force	            Stack Optimized
Approach	            Expand left & right	    NSE + PSE
TC	                    O(N²)	                O(N)
AS	                    O(1)	                O(N)
Easy to understand	    Yes	            Requires stack concept


## Brute force mein O(N²) kyun?
Outer loop N times chalta hai aur har iteration mein left/right traversal worst case mein N tak ja sakta hai.

Interview tip: Pehle brute force ka logic samjho: har bar ko minimum height maan kar maximum width find karna. Phir NSE/PSE se wahi boundaries efficiently find karna seekho.
 */

package Stacks;
import java.util.Stack;

public class LargestRectangleInHistogram {
    // Approach/Pattern: Monotonic Stack + Next Smaller Element (NSE) + Previous Smaller Element (PSE)      [TC:O(N), AS: O(N)]
    public int largestRectangleArea(int[] arr) {                        //heights ki jagah arr liye
        int n = arr.length;
        Stack<Integer> st = new Stack<>();

        //Step 1: Find Next Smaller Element (NSE)   [Right-to-Left Traversal].
        int[] nse = new int[n];
        nse[n-1] = n;                                                   // No smaller element on the right.
        st.push(n-1);
        for(int i=n-2; i>=0; i--){
            while(st.size()>0 && arr[st.peek()] >= arr[i]) st.pop();    // Remove all greater or equal height bars.
            if(st.size()==0) nse[i] = n;                                // Find the nearest smaller bar on the right.
            else nse[i] = st.peek();
            st.push(i);
        }

        while(st.size()>0) st.pop();                                    // Clear stack before calculating PSE.

        //Step 2: Find Previous Smaller Element (PSE)   [Left-to-Right Traversal].
        int[] pse = new int[n];
        pse[0] = -1;                                                    // No smaller element on the left.
        st.push(0);
        for(int i=1; i<n; i++){
            while(st.size()>0 && arr[st.peek()] >= arr[i]) st.pop();    // Remove all greater or equal height bars.
            if(st.size()==0) pse[i] = -1;                               // Find the nearest smaller bar on the left.
            else pse[i] = st.peek();
            st.push(i);
        }

        //Step 3: Calculate maximum rectangular area.
        int maxArea = 0;
        for(int i=0;i<n;i++){
            int area = arr[i] * (nse[i]-pse[i]-1);                      // Calculate area [where, Bar's maximum width: (nse[i]-pse[i]-1), Bar's height: arr[i]
            maxArea = Math.max(maxArea,area);
        }
        return maxArea;
    }


    //Approach: Brute Force        [TC:O(N²), AS: O(1)]
//    public int largestRectangleArea(int[] arr) {
//        int n = arr.length;
//        int maxArea = 0;
//
//        for(int i=0; i<n; i++) {
//            int minHeight = arr[i];
//
//            // Expand towards left.
//            int left = i;
//            while(left >= 0 && arr[left] >= minHeight) left--;
//
//            // Expand towards right.
//            int right = i;
//            while(right < n && arr[right] >= minHeight) right++;
//
//            int width = right - left - 1;// Calculate maximum width for current height.
//            int area = minHeight * width;
//            maxArea = Math.max(maxArea, area);
//        }
//        return maxArea;
//    }
}
