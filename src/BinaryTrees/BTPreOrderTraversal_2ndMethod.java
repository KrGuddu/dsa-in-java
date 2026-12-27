/*
## What does the question ask?
Binary Tree ka traversal karna hai in Preorder: Root → Left → Right.

Example:
        1
       / \
      2   3
     / \   \
    4   5   6

Expected output: [1, 2, 4, 5, 3, 6]


-----------------------------------------------------------------------------------------
Method 1: Recursive DFS     [Preorder Traversal using Recursion (DFS)]          [TC: O(N), AS: O(H)]
## Dry Run
        Tree:
                1
               / \
              2   3
             / \
            4   5


Execution order:
dfs(1)
 |
 |-- ans.add(1)       ans = [1]
 |
 |-- dfs(2)
 |    |
 |    |-- ans.add(2)  ans = [1, 2]
 |    |
 |    |-- dfs(4)
 |    |    |
 |    |    |-- ans.add(4)  ans = [1, 2, 4]
 |    |    |-- dfs(null) -> return
 |    |    |-- dfs(null) -> return
 |    |
 |    |-- dfs(5)
 |         |
 |         |-- ans.add(5)  ans = [1, 2, 4, 5]
 |         |-- dfs(null) -> return
 |         |-- dfs(null) -> return
 |
 |-- dfs(3)
      |
      |-- ans.add(3)  ans = [1, 2, 4, 5, 3]
      |-- dfs(null) -> return
      |-- dfs(null) -> return

Final output: [1, 2, 4, 5, 3]


---------------------------------------------------------------------------------------------------
Method 2: Iterative DFS using Stack         [Preorder Traversal using Iterative DFS (Stack)]        [TC: O(N), AS: O(N)]
## Dry Run (Stack + Tree)
Input tree:
        1
       / \
      2   3
     / \
    4   5


Remember: Stack follows LIFO (Last In, First Out).
    Step	    Operation	        Stack (Bottom → Top)	    ans
    1	        Push 1	            [1]	                        []
    2	        Pop 1, push 3, 2	[3, 2]	                    [1]
    3	        Pop 2, push 5, 4	[3, 5, 4]	                [1, 2]
    4	        Pop 4	            [3, 5]	                    [1, 2, 4]
    5	        Pop 5	            [3]	                        [1, 2, 4, 5]
    6	        Pop 3	            []	                        [1, 2, 4, 5, 3]

Final output: [1, 2, 4, 5, 3]


## Why push Right first and Left second?
Because Stack follows LIFO.
    Push Right (3)
    Push Left  (2)

    Stack:
        2  <- TOP
        3

    Pop() -> 2

Therefore, Left gets processed before Right.
*/


/*
## Both approaches comparison
Parameters	            Method 1: Recursion	            Method 2: Stack
Approach	            DFS	                            Iterative DFS
Data structure	        Call Stack	                    Explicit Stack
Time Complexity	        O(N)	                        O(N)
Auxiliary Space	        O(H)	                        O(N) worst case
Code	                Shorter	                        Slightly longer
Recursion	            Yes	                            No

Here, N = number of nodes and H = height of tree.

## Remember:-
Method 1: For understanding
Method 2: For Interview
 */


//package BinaryTrees;
//import java.util.*;
//
//public class BTPreOrderTraversal_2ndMethod {
//    //Method 1: Recursive DFS       [TC: O(N), AS: O(H)]
//    public void dfs(TreeNode root, ArrayList<Integer> ans) {
//        if (root == null) return;                       // Stop when there is no node.
//        ans.add(root.val);                              // 1. Visit Root first.
//        dfs(root.left, ans);                            // 2. Traverse Left subtree.
//        dfs(root.right, ans);                           // 3. Traverse Right subtree.
//    }
//    public List<Integer> preorderTraversal(TreeNode root) {
//        ArrayList<Integer> ans = new ArrayList<>();
//        dfs(root, ans);
//        return ans;
//    }
//
//
//    //Method 2: Iterative DFS using Stack       [TC: O(N), AS: O(N)]
//    public List<Integer> preorderTraversal(TreeNode root) {
//        List<Integer> ans = new ArrayList<>();
//        if (root == null) return ans;                   //Caution: Base case ko ArrayList se pahle use mat karo, it will give an error.
//
//        Stack<TreeNode> st = new Stack<>();
//        st.push(root);                                  // Push root into stack.
//
//        while (!st.isEmpty()) {
//            TreeNode top = st.pop();                    // Remove top node.
//            ans.add(top.val);                           // Visit the node.
//            if (top.right != null) st.push(top.right);  // Push right first because Stack follows LIFO.
//            if (top.left != null) st.push(top.left);    // Push left second so left is processed first.
//        }
//        return ans;
//    }
//}
