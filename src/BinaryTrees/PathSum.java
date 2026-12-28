/* Approach: DFS (Top-Down) + Recursion + Backtracking-style Target Reduction       [TC:O(N), AS:O(H)]

## What is the question asking?
Check whether the binary tree has at least one root-to-leaf path whose node values add up to targetSum.
Example:
          5
         / \
        4   8
       /   / \
      11  13  4
     /  \       \
    7    2       1

Suppose: targetSum = 22

One valid path: 5 → 4 → 11 → 2
b/q sum of this path is: 5 + 4 + 11 + 2 = 22
Output: true

Important: Path must start at the root and end at a leaf node.


## Dry Run
Consider:
          5
         / \
        4   8
       /   / \
      11  13  4
     /  \       \
    7    2       1


targetSum = 22

Step 1: Start from root (5).
targetSum = 22 - 5 = 17


Step 2: Move to left child (4).
targetSum = 17 - 4 = 13


Step 3: Move to left child (11).
targetSum = 13 - 11 = 2


Step 4: Move to right child (2).
targetSum = 2 - 2 = 0


Now node 2 is a leaf.
targetSum == root.val

0 == 2  // false?

Careful! Here the recursive call has already reached node 2 with targetSum = 2, not 0. The leaf condition checks:
2 == 2 // true

Therefore, output is true.


## Solution Steps
1. If root == null, return false.
2. Check whether the current node is a leaf.
3. If it is a leaf, check targetSum == root.val.
4. Subtract the current node value from targetSum.
5. Recursively search the left and right subtrees.
6. If either subtree returns true, return true using ||.

Important concept: || is used because we need at least one valid root-to-leaf path, not necessarily both paths.


## Complexity Analysis
Let N = number of nodes and H = height of the tree.

TC:	O(N)	=> Each node is visited at most once.
AS:	O(H)	=> Recursive call stack.
- Balanced tree: O(log N)
- Skewed tree: O(N)
 */


/*
## Solution Summary
Que: Humein binary tree mein root se leaf tak ek aisa path find karna hai, jiske sabhi nodes ka sum targetSum ke equal ho.
Sol: Iske liye hum DFS + Recursion use karenge. Hum har node (left and right) par jaakar explore karenge aur har baar current node ki value ko targetSum se subtract karte rahenge. Jaise hi hum leaf/last node par pahunchte hain, check karenge ki remaining targetSum aur leaf node ki value equal hai ya nahi. Agar equal hain toh true, otherwise false return karenge.
Kyun? Kyunki correct path milne par leaf node par remaining target sum hamesha us leaf node ki value ke equal hona chahiye.

Agar left ya right mein se kisi ek path par bhi correct sum mil jata hai, toh answer true hoga (||).


## Solution thinking process
Khud se ye 4 questions poochhe:
1. Kahan se start karna hai? → Root.
2. Kahan tak jaana hai? → Leaf node.
3. Har node par kya karna hai? → Target se current node value subtract.
4. Kab answer decide karna hai? → Leaf node par remaining target check karna hai.

So,Solution: Root se leaf tak jao, har node ki value target se subtract karo aur leaf par remaining target ko check karo.
 */


//package BinaryTrees;
//public class PathSum {
//    public boolean hasPathSum(TreeNode root, int targetSum) {
//        if (root == null) return false;                         // Agar koi node nahi hai, toh yahan se koi path nahi milega.
//        if (root.left == null && root.right == null) {          // Check karo ki hum destination (leaf node) par pahunch gaye hain.         // finish the path at leaf
//            return targetSum == root.val;                       // Check karo ki remaining target aur leaf value equal hain.
//        }
//        return hasPathSum(root.left, targetSum - root.val) ||
//                hasPathSum(root.right, targetSum - root.val);   // Left aur right dono raste explore karo. Current node ki value ko target se subtract karke aage badho.
//    }
//
//    //or
//    public boolean hasPathSum(TreeNode root, int targetSum) {
//        if(root==null) return false;
//        if(root.left==null && root.right==null){        //Diffent is here but logically equivalent
//            if(root.val==targetSum) return true;
//            else return false;
//        }
//        return hasPathSum(root.left, targetSum-root.val) || hasPathSum(root.right, targetSum-root.val);
//    }
//}
