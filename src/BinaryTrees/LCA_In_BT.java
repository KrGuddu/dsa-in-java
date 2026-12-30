/* Approach: Recursive DFS (Postorder Traversal)        [TC: O(N), SC: O(H)]
   More specifically: Bottom-Up Recursion + Divide and Conquer
    - Traversal: Postorder (Left → Right → Root)
    - Technique: Recursive DFS

Explanation: Imagine karo ek family tree hai. Tumhe do members p aur q ka Lowest Common Ancestor/Purbaj find karna hai.
Example:
              3
            /   \
           5     1
          / \   / \
         6   2 0   8
            / \
           7   4


Suppose: p=7, q=4
Then, Dono ka LCA = 2.          //Kyunki 2, dono nodes ka lowest common ancestor hai.

## Solution logic:
Step 1: Root check karo: Agar node hi nahi mila, toh null return.
        if(root == null) return null;

Step 2: Current node target hai kya? : Agar current node 7 ya 4 hai, toh us node ko return kar do.
        if(root.data == p || root.data == q) return root;

Step 3: Left aur Right mein search karo: Dono subtrees mein recursively search karenge.
        Node l = lca(root.left, p, q);
        Node r = lca(root.right, p, q);

Step 4: Dono sides par target mil gaye? : Agar left se ek target mila aur right se doosra, toh current node hi LCA hai.
        if(l != null && r != null) return root;

Step 5: Sirf ek side par mila? : Jo side non-null result de rahi hai, usko parent ke paas forward kar do.
        return (l == null) ? r : l;


## Dry Run
For p = 7, q = 4:

              3
            /   \
           5     1
          / \
         6   2
            / \
           7   4


Node 2 par:
       2
      / \
     7   4


- Left recursion returns node 7.
- Right recursion returns node 4.
- l != null && r != null becomes true.
- Return node 2.
LCA = 2


## Complexity
- T.C. = O(N): Worst case mein har node visit ho sakta hai.
- S.C. = O(H): Recursive call stack, where H is tree height.
 */


/* Remember this line:
Left + Right = LCA found at current node
Only Left OR Right = Pass non-null node to parent.
 */


//package BinaryTrees;
//public class LCA_In_BT {
//    //Approach: Recursive DFS (Postorder Traversal)        [TC: O(N), SC: O(H)]
//    // GFG Solution
//    Node lca(Node root, int p, int q) {
//        if(root == null) return null;                       // If current node is null, target node is not found here.
//        if(root.data == p || root.data == q) return root;   // If current node itself is p or q, return it because it can be an ancestor of the other node.
//        Node l = lca(root.left, p, q);                      // Search for p or q in the left subtree.
//        Node r = lca(root.right, p, q);                     // Search for p or q in the right subtree.
//        if(l != null && r != null) return root;             // If both sides return non-null, p and q exist in different subtrees. Therefore, current node is their LCA.
//        return (l == null) ? r : l;                         // If only one side returns non-null, pass that result to the parent. If both are null, return null.
//    }
//
//
//    //LeetCode Solution
//    //Important: LeetCode 236 guarantees that both p and q exist in the tree. Agar dono nodes present hone ki guarantee nahi hai, toh is implementation ko directly use karne se ek existing target bhi return ho sakta hai, even if the other target is missing.
////    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
////        if(root==null) return null;
////        if(root==p || root==q) return root;                 //chuki (root.val==p) ye wrong statement hai qki root ek TreeNode and p ek integer value hai and (TreeNode != Integer) so, (root==p) right statement hai.
////        TreeNode l = lowestCommonAncestor(root.left,p,q);
////        TreeNode r = lowestCommonAncestor(root.right,p,q);
////        if(l!=null && r!=null) return root;
////        return (l==null) ? r : l;
////    }
//}
