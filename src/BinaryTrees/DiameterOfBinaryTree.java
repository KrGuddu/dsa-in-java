/*
## Code Logic
1. max = 0 se maximum diameter initialize karo.
2. levels() se left aur right subtree ki height calculate karo.
3. Current node se pass hone wala diameter calculate karo: leftLevels + rightLevels.
4. max mein maximum diameter update karo.
5. Current node ki height parent ko return karo.
6. Finally, max return karo.


## Dry Run
Example tree:
          1
         / \
        2   3
       / \
      4   5
     /
    6


Node	Left Height	    Right Height	Diameter
6	    0	            0	            0
4	    1	            0	            1
5	    0	            0	            0
2	    2	            1	            3
3	    0	            0	            0
1	    3	            1	            4

Maximum Diameter = 4 edges

## Important concepts:
- leftLevels + rightLevels → Current node se pass hone wala diameter.
- 1 + Math.max(leftLevels, rightLevels) → Current node ki height.
- max → Entire tree ka maximum diameter.

Interview point: Diameter hamesha root node se pass ho, ye zaroori nahi hai. Isliye har node par diameter calculate karke maximum update karte hain.

Note: Global variable (static int max) ki jagah instance variable (int max) use karna better hai because different Solution objects ka data separate rahega.
 */


package BinaryTrees;

public class DiameterOfBinaryTree {
    //Approach: DFS (Bottom-Up Tree DP)  [Height + Diameter in one traversal]    [TC: O(N), SC: O(H)]
    static int max;
    public int diameter(Node root) {
        max = 0;                                        // Reset maximum diameter for every new test case.
        levels(root);                                   // Calculate height and update diameter simultaneously.
        return max;                                     // Return maximum diameter found in the tree.
    }
    private int levels(Node root) {
        if(root == null) return 0;                      // Height of an empty tree is 0.
        int leftLevels = levels(root.left);             // Calculate the height of left and right subtrees.
        int rightLevels = levels(root.right);
        max = Math.max(max, leftLevels + rightLevels);  // Calculate diameter passing through the current node. Left height + Right height = Number of edges in this path.  // Update max if current diameter is greater than previous maximum.
        return 1 + Math.max(leftLevels, rightLevels);   // Return current subtree height to its parent. 1 represents current node + maximum height of its children.
    }
}



/*
This approach is called DFS (Depth-First Search) using Postorder Traversal with a Bottom-Up Dynamic Programming approach.

More specifically, it is known as: Tree DP (Dynamic Programming on Trees) – Height-based DFS.

Why?
1. DFS: Recursively explores the left and right subtrees.
2. Postorder Traversal: Processes the current node after processing its left and right children.
3. Bottom-Up DP: Calculates subtree heights from the leaves upward and reuses those results.
4. Global Maximum: Updates the diameter at every node while calculating its height.

# Complexity
Time Complexity: O(N) — Each node is visited once.
Space Complexity: O(H) — Recursion stack, where H is the tree height.

# Interview explanation
We can describe this approach as:
"I am using a single-pass postorder DFS approach (Bottom-Up Tree DP), where I calculate the height of each subtree and simultaneously update the maximum diameter."

Key pattern to remember: Whenever a tree problem asks you to calculate something using information from both children and return another value to the parent, think of Postorder DFS + Tree DP.
 */