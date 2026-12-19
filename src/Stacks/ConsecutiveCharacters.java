/* Approach: Single Traversal (Array/String Traversal)      [TC:O(n), SC:O(1)]
Problem: Given a string s, find the maximum power of the string.
Power means the maximum length of a substring containing only one unique character.


## Code Logic
1. Initialize count = 1 and maxCount = 1.
2. Traverse the string from index 1.
3. If current character equals the previous character, increment count.
4. Otherwise, reset count = 1.
5. Update maxCount using Math.max().
6. Return maxCount.

## Key logic:
    if (current == previous) count++;
    else count = 1;
    maxCount = Math.max(maxCount, count);


## Dry Run
Input:
s = "abbcccdddde"

i	Character	Comparison	    count	maxCount
0	a	        Initial	        1	    1
1	b	        Different	    1	    1
2	b	        Same	        2	    2
3	c	        Different	    1	    2
4	c	        Same	        2	    2
5	c	        Same	        3	    3
6	d	        Different	    1	    3
7	d	        Same	        2	    3
8	d	        Same	        3	    3
9	d	        Same	        4	    4
10	e	        Different	    1	    4

Output: 4
The longest consecutive substring is "dddd".


## Complexity Analysis
- Time Complexity: O(n) — traverse the string once.
- Space Complexity: O(1) — only two variables are used.


## This pattern is useful when:
- Finding maximum consecutive repeating characters.
- Finding longest streak of identical elements.
- Counting consecutive 1s in an array.
- Finding longest run of equal numbers.
 */


package Stacks;

public class ConsecutiveCharacters {
    public int maxPower(String s) {
        int count = 1;
        int maxCount = 1;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {   // If current character matches previous character
                count++;
            }
            else {
                count = 1;                          // Reset count when character changes
            }
            maxCount = Math.max(maxCount, count);   // Update maximum consecutive count
        }
        return maxCount;
    }
}


//Recommendation: Solve them in the above order. First understand consecutive character counting, then move to stack-based removal. This will make the transition from LC 1446 to LC 1047 and LC 1209 easier.