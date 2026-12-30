/* Approach: LCA + DFS (Depth Calculation)              [TC:O(N), SC:O(H)]
    Ismein do traversals hain:
    1. Recursive DFS (Postorder) → LCA find karne ke liye.
    2. Recursive DFS (Preorder) → LCA se dono nodes ki depth find karne ke liye.

## Que Purpose: Is problem mein do nodes ke beech minimum distance find karna hai, yani unke beech total number of edges count karne hain.

## Explanation:
Imagine karo tree mein do friends hain: a = 7 aur b = 4.

              1
            /   \
           2     3
          / \
         7   4


Hame find karna hai ki 7 se 4 tak pahunchne ke liye kitni edges cross karni padengi.

Step 1: LCA find karo.
               2
              / \
             7   4

        Dono ka LCA = 2.

Step 2: LCA se dono nodes ki distance find karo.
               2          depth = 0
              / \
             7   4        depth = 1

        - LCA → 7 = 1 edge.
        - LCA → 4 = 1 edge.

Step 3: Dono distances add karo.
        Minimum Distance = 2
        7 → 2 → 4
        1 + 1 = 2 edges

## Important variables
Variable	    Purpose
LCA	            Dono nodes ka lowest common ancestor
depth	        LCA se current node ki distance
dis[0]	        LCA se node a ki distance
dis[1]	        LCA se node b ki distance


## int[] dis = {0,0} kyun use kiya?
Java mein primitive int pass by value hota hai. Array pass karne se hum recursive calls ke through same array ke elements update kar sakte hain.


## Complexity
LCA traversal : O(N)
Distance DFS  : O(N)
Total TC      : O(N)
SC            : O(H)

Note: Dono traversals sequentially chalte hain, isliye time complexity O(N + N) = O(N), O(N²) nahi.

Ek improvement: Is solution mein LCA find karne ke baad poore LCA subtree ko traverse karte ho. Isliye worst case mein O(N) additional traversal hota hai. LCA se target tak individual distance find karke bhi solution likh sakte ho, lekin current approach bilkul valid hai.
 */


//package BinaryTrees;
//public class MinDistBtw2NodesInBT {
//    public int findDist(Node root, int a, int b) {
//        Node LCA = lca(root, a, b);                         // Step 1: Find Lowest Common Ancestor of a and b.
//        int[] dis = {0, 0};                                 // dis[0] = Distance from LCA to node a. dis[1] = Distance from LCA to node b.
//        dfs(LCA, a, b, 0, dis);                       // Step 2: Calculate distances of both nodes from LCA.
//        return dis[0] + dis[1];                             // Step 3: Total distance = Distance(a) + Distance(b).
//    }
//    private void dfs(Node root, int a, int b, int depth, int[] dis) {
//        if(root == null) return;                            // Stop if node is null.
//        if(root.data == a) dis[0] = depth;                  // If current node is a, store its distance from LCA.
//        if(root.data == b) dis[1] = depth;                  // If current node is b, store its distance from LCA.
//        dfs(root.left, a, b, depth+1, dis);           // Search for both nodes in the left subtree.
//        dfs(root.right, a, b, depth+1, dis);          // Search for both nodes in the right subtree.
//    }
//    Node lca(Node root, int p, int q) {                     // Recursive DFS + Postorder approach to find LCA.
//        if(root == null) return null;
//        if(root.data == p || root.data == q) return root;   // If current node is either p or q, return it.
//        Node l = lca(root.left, p, q);                      // Search in left and right subtrees.
//        Node r = lca(root.right, p, q);
//        if(l != null && r != null) return root;             // If both sides return non-null, current node is LCA.
//        return (l == null) ? r : l;                         // Otherwise, return whichever side contains a target.
//    }
//}