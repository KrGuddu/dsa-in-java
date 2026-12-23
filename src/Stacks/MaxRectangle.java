/* Pattern: Matrix + Monotonic Stack        [TC: O(m × n), AS: O(n)]

Ye problem Maximum Rectangular Area in a Histogram ka extension hai.
Hamare previous problem(LC.84) mein histogram ki heights directly given thi. Is problem mein binary matrix di gayi hai, aur humein uske andar maximum area ka rectangle find karna hai jismein saare elements 1 hon.
Ismein do concepts combine ho rahe hain:
1. Matrix ko Histogram mein convert karna.
2. Har row par Histogram Maximum Area algorithm apply karna.

### Question kya kehna chahta hai?
Example:
mat = {
    {0, 1, 1, 0},
    {1, 1, 1, 1},
    {1, 1, 1, 1},
    {1, 1, 0, 0}
};


Hame matrix ke andar maximum size ka rectangular area find karna hai, jismein har cell ki value 1 ho.


Yahan maximum rectangle:
- Height = 2 rows
- Width = 4 columns
- Area = 2 × 4 = 8
Answer = 8


### Main concept – Matrix ko Histogram mein convert karna
Sabse important part hamara code ka ye hai:
    for(int i=1; i<m; i++) {
        for(int j=0; j<n; j++) {
            if(mat[i][j] == 1) mat[i][j] += mat[i-1][j];
        }
    }


Iska kaam kya hai?
- Har cell mein consecutive 1s ki height calculate karna, current row se upar ki taraf.
- Rules:
    - Agar current cell 0 hai, toh height 0 hi rahegi.
    - Agar current cell 1 hai, toh previous row ki height mein 1 add kar do.
- Formula:
  mat[i][j] = mat[i][j] + mat[i-1][j]

Sirf tab jab mat[i][j] == 1.


### Complete Dry Run – Matrix to Histogram
Original matrix:
        j=0  1  2  3
i=0      0  1  1  0
i=1      1  1  1  1
i=2      1  1  1  1
i=3      1  1  0  0


Step 1: Row 0
        First row ko as it is rakhenge, kyunki uske upar koi row nahi hai.
        0  1  1  0


Step 2: Row 1
Har column mein check karo:

                 j=0    1    2    3
        i=0       0     1    1    0
        i=1      1+0   1+1  1+1  1+0
        i=2       1     1    1    1
        i=3       1     1    0    0

        Result:
        0  1  1  0
        1  2  2  1


Step 3: Row 2
        i=0       0    1    1    0
        i=1       1    2    2    1
        i=2      1+1  1+2  1+2  1+1
        i=3       1    1    0    0

        Result:
        0  1  1  0
        1  2  2  1
        2  3  3  2


Step 4: Row 3
        Column	Current	Previous	New height
        i=0       0    1   1  0
        i=1       1    2   2  1
        i=2       2    3   3  2
        i=3      1+2  1+3  0  0             =>Sirf addition sirf 1 me karege na ki 0 me v.

        Final converted matrix:
        0  1  1  0
        1  2  2  1
        2  3  3  2
        3  4  0  0


# Ab har row par Histogram algorithm apply hoga
Hamara code:
    int max = 0;
    for(int[] row : mat) {
        int area = getMaxArea(row);
        max = Math.max(max, area);
    }
    return max;


Yahan for-each loop har row ko histogram maan raha hai.
Row	    Histogram	        Maximum Area
0	    [0, 1, 1, 0]	    2
1	    [1, 2, 2, 1]	    4
2	    [2, 3, 3, 2]	    8
3	    [3, 4, 0, 0]	    6

Final Answer = 8

Important: Row 2 ke histogram [2, 3, 3, 2] mein minimum height 2 hai aur width 4 hai.
Height = 2
Width  = 4
Area = 2 * 4 = 8

Ye rectangle original matrix ki rows 1–2 aur columns 0–3 ko represent karta hai.


### Complexity Analysis
Let:
- m = Number of rows
- n = Number of columns

Operation	                            Time Complexity
Matrix to histogram conversion	        O(m × n)
Processing all histograms	            O(m × n)
Total TC	                            O(m × n)

Auxiliary Space: O(n)
Reason:
- Stack = O(n)
- NSE array = O(n)
- PSE array = O(n)
Matrix ko in-place modify kiya hai, isliye additional matrix create nahi hoti.


## Interview Notes
1. Pattern: Matrix + Monotonic Stack
2. Main concept:
    1. Convert each matrix row into histogram heights.
    2. Calculate maximum rectangle for every histogram.
    3. Return the maximum area across all rows.
3. Important condition:
    if(mat[i][j] == 1) mat[i][j] += mat[i-1][j];

4. Previous problem reused: Maximum Rectangular Area in a Histogram (GFG).
5. Complexity:
    - TC: O(m × n)
    - AS: O(n)


### Dono problems ka connection yaad rakho
Problem	                                        Main task
Maximum Rectangular Area in Histogram	        Given heights se maximum rectangle
Max Rectangle in Binary Matrix	                Matrix ko histogram mein convert karke maximum rectangle

Important observation: Matrix ki har row ek possible histogram base hai. Har row ko base maan kar maximum rectangle calculate karoge, toh poori matrix ka maximum rectangle mil jayega.
 */


package Stacks;
import java.util.Stack;

public class MaxRectangle {
    // Returns area of the largest rectangle containing only 1s.
    public int maxArea(int mat[][]) {
        int m = mat.length, n = mat[0].length;
        for(int i = 1; i < m; i++) {                            // Step 1: Convert each row into histogram heights.
            for(int j = 0; j < n; j++) {
                if(mat[i][j] == 1) mat[i][j] += mat[i-1][j];    // If current cell is 1, add the height of consecutive 1s from the previous row.
            }
        }
        int max = 0;
        for(int[] row : mat) {                                  // Step 2: Treat each row as a histogram.
            int area = getMaxArea(row);                         // Find the maximum rectangular area for the current histogram.
            max = Math.max(max, area);                          // Update the maximum rectangle area.
        }
        return max;
    }

    // Calculates maximum rectangular area in a histogram.
    public static int getMaxArea(int arr[]) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();

        // Step 1: Find Next Smaller Element (NSE) for every index.
        int[] nse = new int[n];
        nse[n-1] = n;                                                   // No smaller element on the right.
        st.push(n-1);
        for(int i = n-2; i >= 0; i--) {                                 // Traverse from right to left.
            while(st.size() > 0 && arr[st.peek()] >= arr[i]) st.pop();  // Remove all greater or equal height bars.
            if(st.size() == 0) nse[i] = n;                              // Store the index of the nearest smaller element on the right.
            else nse[i] = st.peek();
            st.push(i);                                                 // Push current index into the stack.
        }

        while(st.size() > 0) st.pop();                                  // Clear the stack before calculating PSE.

        // Step 2: Find Previous Smaller Element (PSE) for every index.
        int[] pse = new int[n];
        pse[0] = -1;                                                    // No smaller element on the left.
        st.push(0);
        for(int i = 1; i < n; i++) {                                    // Traverse from left to right.
            while(st.size() > 0 && arr[st.peek()] >= arr[i]) st.pop();  // Remove all greater or equal height bars.
            if(st.size() == 0) pse[i] = -1;                             // Store the index of the nearest smaller element on the left.
            else pse[i] = st.peek();
            st.push(i);                                                 // Push current index into the stack.
        }

        // Step 3: Calculate maximum rectangular area.
        int maxArea = 0;
        for(int i = 0; i < n; i++) {
            int width = nse[i] - pse[i] - 1;                            // Calculate maximum width between PSE and NSE.
            int area = arr[i] * width;                                  // Current bar's height * maximum possible width.
            maxArea = Math.max(maxArea, area);                          // Update maximum area.
        }
        return maxArea;
    }
}
