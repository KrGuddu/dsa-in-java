/*
## What is the question asking?
LeetCode 101 asks whether a binary tree is a mirror of itself around its center.

Example 1:
          1
        /   \
       2     2
      / \   / \
     3   4 4   3

Output: true

Example 2:
          1
        /   \
       2     2
        \     \
         3     3

Output: false


### Dry Run (Approach1)
Initially:
          1
        /   \
       2     2
      / \   / \
     3   4 4   3


Step 1: Invert the left subtree.
          1
        /   \
       2     2
      / \   / \
     4   3 4   3


Step 2: Compare both subtrees using isSameTree().
Left subtree:       Right subtree:

      2                   2
     / \                 / \
    4   3               4   3


Both have the same structure and values.
Output: true

 */


/*
## Approach1 kaise socha?
Question pooch raha hai: Kya left subtree aur right subtree ek-dusre ke mirror images hain?

Humein already do concepts pata hain:
- LC 226 – Invert Binary Tree: Kisi tree ko mirror kar sakte hain.
- LC 100 – Same Tree: Do trees ko compare kar sakte hain.

Sochne ka logic: Agar left subtree ko invert kar dein, toh dono subtrees same hone chahiye.
Therefore: Invert Left Subtree + Compare Both Subtrees = Symmetric Tree

## Solution Steps (Short)
1. If root == null, return true.
2. Invert the left subtree using invertTree(root.left).
3. Compare the inverted left subtree with the right subtree using isSameTree().
4. If both subtrees are identical, return true; otherwise, return false.
 */


//package BinaryTrees;
//public class SymmetricTree {
//    //Approach1: DFS + Recursion (Invert Tree + Compare)    [TC: O(N), AS: O(H)]    [It modifies the original tree]
//    public boolean isSymmetric(TreeNode root) {     //Question me sirf ye class diya hai
//        if (root == null) return true;
//        invertTree(root.left);                      //Also we can write "root.right".  =>dono me se koe ek likho.
//        return isSameTree(root.left, root.right);
//    }
//    public boolean isSameTree(TreeNode p, TreeNode q) {
//        if(p==null && q==null) return true;
//        if(p==null || q==null) return false;
//        if(p.val != q.val) return false;
//
//        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
//    }
//    public TreeNode invertTree(TreeNode root) {
//        if(root==null) return null;
//        TreeNode temp = root.left;
//        root.left = root.right;
//        root.right = temp;
//        invertTree(root.left);
//        invertTree(root.right);
//        return root;
//    }
//
//
//    //Approach2 (Better): DFS + Recursion (Direct Mirror Comparison)       [TC: O(N), AS: O(H)]    [It does not modify the original tree]
//    //There is no need to Invert the tree for this problem
//    public boolean isSymmetric(TreeNode root) {
//        if (root == null) return true;
//        return isMirror(root.left, root.right);
//    }
//    public boolean isMirror(TreeNode p, TreeNode q) {
//        if (p == null && q == null) return true;                        // Both nodes are null
//        if (p == null || q == null) return false;                       // Only one node is null
//        if (p.val != q.val) return false;                               // Values must match
//        return isMirror(p.left, q.right) && isMirror(p.right, q.left);  // Compare opposite children (mirror positions)   //IMPORTANT: Invert hone ke baad p ka left q ki right banega and p ka right q ki left banega
//    }
//}
