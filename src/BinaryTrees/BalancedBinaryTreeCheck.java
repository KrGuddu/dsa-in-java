/*
## Question Meaning?
Ek Binary Tree diya hai. Check karna hai ki tree Height Balanced hai ya nahi.

Tree Balanced tab hota hai jab har node ke liye: Height(LST) - Height(RST)| <= 1
Matlab kisi bhi node ke left aur right subtree ki height ka difference 1 se zyada nahi hona chahiye.

## Code Logic (Global Flag Approach):
Logic in short:
1. flag = true se initially tree ko balanced assume karte hain.
2. levels() har node ke left aur right subtree ki height calculate karta hai.
3. Agar height difference 1 se zyada hai, toh flag = false.
4. Recursion complete hone ke baad flag return kar dete hain.


## Code Logic (Without Global Flag Approach):
1. Current node ke left aur right subtree ki height calculate karo.
2. Agar difference 1 se zyada hai, toh false return karo.
3. Otherwise, recursively left aur right subtree ko check karo.
4. Dono balanced honge tabhi entire tree balanced hoga.


## Dry Run (Global Flag Approach)
Example1: Balanced Tree

              1
            /   \
           2     3
          / \   /
         4   5 6


levels() bottom-up recursion work karega.
Node	Left Height	        Right Height	    Difference	    Returned Height
4	    0	                0	                0	            1
5	    0	                0	                0	            1
2	    1	                1	                0	            2
6	    0	                0	                0	            1
3	    1	                0	                1	            2
1	    2	                2	                0	            3

Final:
flag = true;
return true;


Example2: Unbalanced Tree
              1
             /
            2
           /
          3
         /
        4


Node 2 par:
leftLevels  = 2
rightLevels = 0

Math.abs(2 - 0) = 2

2 > 1
flag = false;

Ab chahe recursion baaki nodes ki height calculate kare, flag false hi rahega.


## Complexity
Approach 2: Using Global Flag
- Time Complexity: O(N) — har node exactly ek baar visit hota hai.
- Auxiliary Space: O(H) — recursion stack.
  - Balanced tree: O(log N)
  - Skewed tree: O(N)

Approach 1 (Brute Force): Without Global Flag
- Time Complexity: O(N²) worst case — height baar-baar calculate hoti hai.
- Auxiliary Space: O(N) worst case.


### Important Points:
Approach 2 mein levels() ek hi kaam ke andar do responsibilities handle karta hai:
1. Current subtree ki height return karna.
2. Current node balanced hai ya nahi, check karna.

Approach 1 mein height aur balance checking separate recursive calls mein hoti hai, isi wajah se repeated work hota hai.

## Recommendation: Production-quality code mein global static flag avoid karna better hai, kyunki multiple calls ke beech shared state ka issue aa sakta hai.
 */


package BinaryTrees;

public class BalancedBinaryTreeCheck {
    // Approach 2: Using Global Flag (Optimized)        [TC: O(N), SC: O(H)]
    static boolean flag;
    public boolean isBalanced(Node root) {
        if(root == null) return true;                   // Empty tree is always balanced.
        flag = true;                                    // Reset flag for every new function call.
        levels(root);                                   // Calculate height of every subtree and check balance.
        return flag;                                    // If any node is unbalanced, flag will be false.
    }
    private int levels(Node root) {
        if(root == null) return 0;                      // Height of an empty tree is 0.
        int leftLevels = levels(root.left);             // First calculate the height of left and right subtrees.
        int rightLevels = levels(root.right);
        if(Math.abs(leftLevels - rightLevels) > 1) {    // At every node, check whether height difference is greater than 1.
            flag = false;                               // Tree is unbalanced.
        }
        return 1 + Math.max(leftLevels, rightLevels);   // Return current subtree height to its parent. 1 represents current node(root) height + maximum height of its children.
    }


    //Approach 1 (Brute Force): Without Global Flag (Using Recursion + Height Function)         [TC: O(N²), SC: O(H)]
//    public boolean isBalanced(Node root) {
//        if(root == null) return true;                                   // Empty tree is always balanced.
//        int leftLevels = levels(root.left);                             // Calculate the height of left and right subtrees.
//        int rightLevels = levels(root.right);
//        if(Math.abs(leftLevels - rightLevels) > 1) {                    // If height difference is greater than 1, current node is unbalanced.
//            return false;
//        }
//        return isBalanced(root.left) && isBalanced(root.right);         // Check whether left and right subtrees are also balanced. Both must be balanced for the entire tree to be balanced.
//    }
//    private int levels(Node root) {
//        if(root == null) return 0;                                      // Height of an empty tree is 0.
//        return 1 + Math.max(levels(root.left), levels(root.right));     // Calculate height recursively: 1 for current node + maximum height of left and right subtrees.
//    }
}
