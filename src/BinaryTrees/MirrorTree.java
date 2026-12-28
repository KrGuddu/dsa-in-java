/*
------------------ Approach1: DFS + Recursion – Swap first, then invert subtrees ----------------------------
## How it works?
Consider this tree:

Before inversion:
          4
        /   \
       2     7
      / \   / \
     1   3 6   9


Step 1: Swap children of node 4.
          4
        /   \
       7     2
      / \   / \
     6   9 1   3


Step 2: Recursively invert the left subtree (7).
          4
        /   \
       7     2
      / \   / \
     9   6 1   3


Step 3: Recursively invert the right subtree (2).
          4
        /   \
       7     2
      / \   / \
     9   6 3   1


Now, This is Final Inverted Tree.


----------------- Approach2: DFS + Recursion – Invert first, then swap ------------------------------------------
This Approach is also correct.

## Why does it work?
1. invertTree(root.left) – Inverts the original left subtree.
2. Swap – Original right subtree comes to the left.
3. invertTree(root.left) – Inverts the original right subtree because it is now on the left.
Notice that after swapping, the original right subtree becomes root.left.


----------------------- Complexity (for both solutions) ---------------------
TC: O(N)    : Every node is visited once.
AS:O(H)     : Recursion stack

Where:
- N = Number of nodes.
- H = Height of the tree (recursion stack).

 */

//package BinaryTrees;
//public class TreeNode {
//     int val;
//     TreeNode left;
//     TreeNode right;
//     TreeNode() {}
//     TreeNode(int val) { this.val = val; }
//     TreeNode(int val, TreeNode left, TreeNode right) {
//         this.val = val;
//         this.left = left;
//         this.right = right;
//     }
//}
//public class MirrorTree {
//    //Approach1: DFS + Recursion – Swap first, then invert subtrees     [TC: O(N), AS:O(H)]
//    public TreeNode invertTree(TreeNode root) {
//        if (root == null) return null;      //null ka mirror null hi hota hai.
//
//        // Step 1: Swap left and right child
//        TreeNode temp = root.left;
//        root.left = root.right;
//        root.right = temp;
//
//        // Step 2: Invert left and right subtrees
//        invertTree(root.left);
//        invertTree(root.right);
//
//        return root;
//    }
//
//
//    //Approach2: DFS + Recursion – Invert first, then swap          [TC: O(N), AS:O(H)]         //SPECIAL METHODS [Ya to dono me left kar do ya right kar do]
//    public TreeNode invertTree(TreeNode root) {
//        if (root == null) return null;  //null ka mirror null hi hota hai.
//
//        invertTree(root.left);          // Step 1: Invert left subtree
//        TreeNode temp = root.left;      // Step 2: Swap left and right child
//        root.left = root.right;
//        root.right = temp;
//        invertTree(root.left);          // Step 3: Invert left subtree again (which was originally right)
//
//        return root;
//    }
//}



/*
Que: Kya isme inorder kam karega?
Ans: Nhi, Kam nhi karega qki invertTree(root.left) ko swap se pehle call kar diya hai.
Technically, recursion calls aur swap ka order badal sakte ho, lekin agar pehle ek subtree invert karte ho, to swap ke baad usi subtree ko dobara invert karne se bachna hoga.


Note: This code is also working b/q Recursive calls → swap
invertTree(root.left);
invertTree(root.right);
TreeNode temp = root.left;
root.left = root.right;
root.right = temp;

 */