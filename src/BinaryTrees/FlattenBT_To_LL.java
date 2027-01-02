/* Question Meaning?
Given a Binary Tree, convert it into a Linked List such that:
1. Follow Preorder Traversal: Root → Left → Right.
2. Every node's left pointer must be null.
3. Every node's right pointer must point to the next node.
4. Modify the original tree; don't create new nodes.

Example:
Original Binary Tree
        1
       / \
      2   5
     / \   \
    3   4   6


Preorder Traversal: 1 → 2 → 3 → 4 → 5 → 6
Flattened Linked List: 1 → 2 → 3 → 4 → 5 → 6 → null
All left pointers = null
 */


/* Approach1: Recursive DFS + In-place Flattening
## Dry run
Original tree:
        1
       / \
      2   5
     / \   \
    3   4   6


Step 1: At root = 1
    Node lst = root.left;  // 2
    Node rst = root.right; // 5

    We save both subtrees before changing pointers.

Step 2: Flatten left subtree
    flatten(lst);

    Node 2 gets flattened:
        2
         \
          3
           \
            4


Step 3: Flatten right subtree
    flatten(rst);

    Node 5 gets flattened:
    5
     \
      6


Step 4: Connect root with left subtree
    root.right = lst;

    Now: 1 → 2 → 3 → 4


Step 5: Find the last node
    Node last = root;
    while (last.right != null) last = last.right;

    Movement of last:
    last = 1
    last = 2
    last = 3
    last = 4  // Last node


Step 6: Connect right subtree
    last.right = rst;

    Final result: 1 → 2 → 3 → 4 → 5 → 6 → null


## Why don't we need root.right = null?
We have written:
    Node rst = root.right;
    root.left = null;

At this point, root.right still contains its original right subtree.

But later: root.right = lst;

This replaces the original right pointer with the flattened left subtree.
We already saved the original right subtree in rst, so it is not lost.
Therefore, explicitly writing root.right = null is unnecessary.


## Complexity Analysis
Operation	                            Complexity
Flatten left subtree	                Depends on subtree
Flatten right subtree	                Depends on subtree
Find last node using while loop	        O(n) worst case

- Time Complexity: O(n²) worst case.
- Auxiliary Space: O(h) due to recursion.


## Why O(n²)?
Consider a completely left-skewed tree:
    1
    |
    2
    |
    3
    |
    4
    |
    5


At every recursive call, the while loop traverses the already flattened left subtree to find its last node.

Total work: 1+2+3+...+(n-1)=O(n^2)
 */


package BinaryTrees;
import java.util.ArrayList;

public class FlattenBT_To_LL {
    //Approach1: Recursive DFS + In-place Flattening      [TC: O(n²) worst case, SC: O(h)]        [Technique: Flatten subtrees recursively, then connect them]
//    public void flatten(Node root) {
//        if (root == null) return;
//        Node lst = root.left;       // Save original left and right subtrees
//        Node rst = root.right;
//
//        root.left = null;               // Flattened list must not have left pointers
//        // root.right = null;           // (root.left = null) is sufficient. So, we don't need this Because we save the original right subtree in rst before modifying pointers, and eventually reconnect it using: last.right = rst;
//        flatten(lst);                   // Flatten left subtree
//        flatten(rst);                   // Flatten right subtree
//        root.right = lst;               // Connect root to flattened left subtree
//        Node last = root;               // Find the last node of flattened left subtree     //ye lst ka last element hoga
//        while (last.right != null) {    // Traverse the flattened left subtree to find its last (rightmost) node
//            last = last.right;          // Move to the next node
//        }
//        last.right = rst;               // Connect last node of left subtree to right subtree
//    }


    //Approach2: Preorder Traversal(DFS) using ArrayList.       [TC: O(n), SC: O(n)]        [Technique: Store nodes, then rearrange pointers]
    public void flatten(Node root) {
        if (root == null) return;
        ArrayList<Node> arr = new ArrayList<>();        // Stores nodes in Preorder Traversal
        dfs(root, arr);                                 // Collect all nodes: Root → Left → Right

        for (int i = 0; i < arr.size() - 1; i++) {      // Connect every node with its next node
            Node a = arr.get(i);                        // Current node
            Node b = arr.get(i + 1);                    // Next node
            a.right = b;                                // Connect current node to next node
            a.left = null;                              // Remove left connection
        }
        Node last = arr.get(arr.size() - 1);            // Last node should point to null
        last.left = null;
        last.right = null;
    }
    private static void dfs(Node root, ArrayList<Node> arr) {
        if (root == null) return;
        arr.add(root);          // 1. Visit Root
        dfs(root.left, arr);    // 2. Visit Left Subtree
        dfs(root.right, arr);   // 3. Visit Right Subtree
    }
}



/* ArrayList method vs Recursive method
Point	                ArrayList + DFS	            Recursive approach
Traversal	            Preorder	                Preorder
Extra data structure	ArrayList	                No ArrayList
Time Complexity	        O(n)	                    O(n²) worst case
Auxiliary Space	        O(n)	                    O(h)
Node connections	    After traversal	            During recursion
 */