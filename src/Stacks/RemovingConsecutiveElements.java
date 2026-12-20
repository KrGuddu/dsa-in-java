/* Approach: Two Pointers (In-place Modification)       [TC:O(n), AS:O(1)]
   Main Concept: Array Traversal + Two Pointers / In-place Removal

## What does the question mean?
You are given:
- An integer array arr[].
- Two special numbers x and y.

You need to remove consecutive duplicate occurrences of x and y.

Important: Only consecutive occurrences of the special numbers should be removed. Other numbers must remain unchanged.

For example:
    arr = [2, 1, 2, 2, 2, 5]
    x = 1, y = 2

Here:
    - 2 2 → remove one occurrence.
    - 1 → keep it.
    - 2 2 → remove one occurrence.
    - 5 → keep it.

Final result: [2, 1, 2, 5]

We keep one element from every consecutive group of x or y.

## More examples
    Input array	        x	    y	    Output	        Explanation
    [2,1,2,2,2,5]	    1	    2	    [2,1,2,5]	    Keep one from each consecutive special group
    [1,1,1,2,2,3]	    1	    2	    [1,2,3]	        Reduce consecutive groups to one
    [4,4,5,5,5,6]	    4	    5	    [4,5,6]	        Keep one from each group
    [1,2,1,2]	        1	    2	    [1,2,1,2]	    No adjacent equal elements
    [1,1,2,2]	        1	    2	    [1,2]	        One element remains from each group



## Dry Run
Input:
    arr = [2, 1, 2, 2, 2, 5]
    x = 1
    y = 2


We use:
- i = traversing pointer.
- j = position where the next valid element is stored.

    i	    arr[i]	    Condition	                Action	    Result
    0	    2	        Special	                    Keep	    [2]
    1	    1	        Special, different	        Keep	    [2,1]
    2	    2	        Special, different	        Keep	    [2,1,2]
    3	    2	        Same as previous kept	    Skip	    [2,1,2]
    4	    2	        Same as previous kept	    Skip	    [2,1,2]
    5	    5	        Not special	                Keep	    [2,1,2,5]

Output: [2, 1, 2, 5]


## Complexity Analysis
Complexity	        Value	Reason
Time	            O(n)	One traversal
Auxiliary Space	    O(1)	In-place modification
Output array space	O(n)	Arrays.copyOf() creates the result


## Most important difference
Compare these two problems:

Problem A: Remove Consecutive Two Same
    Input:  aaabb
    Output: ab

    Here, duplicate pairs are deleted repeatedly.

Problem B: Removing Consecutive Elements
    Input:  [2, 2, 2, 5, 5]
    x = 2, y = 5

    Output: [2, 5]


Here, duplicates are not deleted completely. Only extra consecutive occurrences are removed.
My recommendation: Learn this as an in-place array compression pattern using two pointers. It is related to the string duplicate-removal problems, but its operation is different from stack-based cancellation.
 */


package Stacks;
import java.util.Arrays;

public class RemovingConsecutiveElements {
    // Approach: Two Pointers (In-place Modification)       [TC:O(n), AS:O(1)]
    public int[] remove_special_consecutive(int[] arr, int x, int y) {
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x || arr[i] == y) {                   // Check whether current element is special
                if (j > 0 && arr[j - 1] == arr[i]) continue;    // Skip if same special element is already kept
            }
            arr[j] = arr[i];                                    // Keep the current element
            j++;
        }
        return Arrays.copyOf(arr, j);                           // Copy only the valid elements
    }
}

//Note: Add import java.util.Arrays; if required. The method signature may need adjustment to match the GFG driver code.