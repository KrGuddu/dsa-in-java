// Pattern: Matrix + Monotonic Stack        [TC: O(m × n), AS: O(m × n)]

/* Important: GFG vs LeetCode conversion
GFG mein hamne original matrix ko directly modify kiya tha:
    if(mat[i][j] == 1) mat[i][j] += mat[i-1][j];

LeetCode mein input char[][] hai, isliye maine separate int[][] mat banaya hai.
    if(matrix[i][j] == '1') {
        mat[i][j] = 1;
        if(i > 0) mat[i][j] += mat[i-1][j];
    }

Isse original input matrix modify nahi hoti.

## Complexity
Complexity	        Value
Time Complexity	    O(m × n)
Auxiliary Space	    O(m × n)

Yahan int[][] mat ke liye O(m × n) extra space use hua hai.


## Revision connection:
Three related problems
1. GFG – Maximum Rectangular Area in Histogram
   - NSE + PSE + Monotonic Stack
2. GFG – Max Rectangle
   - Matrix to Histogram + Previous problem
3. LeetCode 85 – Maximal Rectangle
   - Same approach as GFG Max Rectangle

Interview tip: LeetCode 85 solve karne ke liye GFG Max Rectangle ka approach directly reuse kar sakte ho.
 */


package Stacks;
import java.util.Stack;

public class MaxRectangle_LC85 {
    public int maximalRectangle(char[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        // Step 1: Convert each row into histogram heights.
        int[][] mat = new int[m][n];
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(matrix[i][j] == '1') {                   // If current cell is '1', calculate consecutive 1s height using the previous row.
                    mat[i][j] = 1;
                    if(i > 0) mat[i][j] += mat[i-1][j];
                }
            }
        }
        int max = 0;
        for(int[] row : mat) {                              // Step 2: Treat each row as a histogram.
            int area = getMaxArea(row);                     // Find maximum rectangular area in current histogram.
            max = Math.max(max, area);                      // Update overall maximum area.
        }
        return max;
    }

    // Calculates maximum rectangular area in a histogram.
    public static int getMaxArea(int arr[]) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();

        // Step 1: Find Next Smaller Element (NSE).
        int[] nse = new int[n];
        nse[n-1] = n;
        st.push(n-1);
        for(int i = n-2; i >= 0; i--) {                                 // Traverse from right to left.
            while(st.size() > 0 && arr[st.peek()] >= arr[i]) st.pop();  // Remove greater or equal height bars.
            if(st.size() == 0) nse[i] = n;                              // Store nearest smaller element's index on right.
            else nse[i] = st.peek();
            st.push(i);
        }

        while(st.size() > 0) st.pop();                                  // Clear stack before finding PSE.

        // Step 2: Find Previous Smaller Element (PSE).
        int[] pse = new int[n];
        pse[0] = -1;
        st.push(0);
        for(int i = 1; i < n; i++) {                                    // Traverse from left to right.
            while(st.size() > 0 && arr[st.peek()] >= arr[i]) st.pop();  // Remove greater or equal height bars.
            if(st.size() == 0) pse[i] = -1;                             // Store nearest smaller element's index on left.
            else pse[i] = st.peek();
            st.push(i);
        }

        // Step 3: Calculate maximum rectangular area.
        int maxArea = 0;
        for(int i = 0; i < n; i++) {
            int width = nse[i] - pse[i] - 1;                            // Width = NSE - PSE - 1.
            int area = arr[i] * width;                                  // Area = Height * Width.
            maxArea = Math.max(maxArea, area);
        }
        return maxArea;
    }
}
