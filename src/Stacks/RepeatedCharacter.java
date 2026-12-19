/* Approach: Frequency Array (Two Traversals)           [TC:O(n), SC:O(1)]

## What does the question mean?
Given a string containing lowercase English letters, find the first character from left to right that appears more than once in the string.
If no character repeats, return '#'.

Important: First repeating character means the character whose second occurrence appears earliest, NOT necessarily the character whose first occurrence is earliest.

## Example
    Input:  geeksforgeeks
    Output: g


Dry understanding:
    g → First occurrence
    e → First occurrence
    e → Repeated!


Actually, the GFG problem's expected output is g because it asks for the repeating character whose first occurrence is earliest.

So the correct interpretation for this particular problem is:
    g → First occurrence at index 0
    e → First occurrence at index 1
    g → Repeated at index 8

Answer = g


## Dry Run
Input:
s = "geeksforgeeks"


Frequency:
Character	Frequency
g	        2
e	        4
k	        2
s	        2
f	        1
o	        1
r	        1

Second traversal:
Index	Character	Frequency	Condition
0	    g	        2	        True → Return g
Output: g

## Complexity
Complexity	Value	Reason
Time	    O(n)	Two traversals
Space	    O(1)	Fixed array of 26


## Important difference to remember:
- Consecutive Characters: Characters must be adjacent.
- Repeated Character: Characters can appear anywhere in the string.


## For example:
Input: "abca"
Consecutive duplicate? No
Repeated character? Yes → a


## One important correction: There are two common interpretations of first repeating character:
1. Earliest first occurrence among repeating characters → this GFG problem returns g.
2. Earliest second occurrence → for "geeksforgeeks", the answer is e.

 */


package Stacks;

public class RepeatedCharacter {
    char firstRep(String s) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {  // Step 1: Count frequency of each character
            freq[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i < s.length(); i++) {  // Step 2: Find the first character whose frequency > 1
            char ch = s.charAt(i);
            if (freq[ch - 'a'] > 1) return ch;
        }
        return '#';                             // No repeating character found
    }
}
