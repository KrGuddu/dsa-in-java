/* Question
Find all paths that:
- Start from the root node.
- End at any node (not necessarily a leaf).
- Have a sum equal to the given target sum.

For example:
          1
         / \
        2   3
       / \
      4   5

Target sum = 8
Possible paths: 1 → 2 → 5 = 8
Output: [[1, 2, 5]]

Notice that the path doesn't need to end at a leaf node.    =>In gfg
 */


/*
Note: Both solution finds Root-to-Any-Node paths, not just Root-to-Leaf paths.

-------------------- for gfg -------------------------
## Complexity Analysis
Let n = total number of nodes and h = tree height.

Complexity              Analysis
Time	                O(n × h) worst case, including copying valid paths
Auxiliary Space	        O(h) recursion + current path
Output Space	        Depends on number and length of valid paths

For a completely skewed tree, worst-case time can be O(n²), because copying a path can take O(h) time at each node.


------------- for leetcode ---------------
## Complexity Analysis
Let n = number of nodes and h = tree height.

Complexity	        Value
Time	            O(n × h) worst case
Auxiliary Space	    O(h)
Output Space	    O(k × h), where k = number of valid paths

# Why O(n × h)?
- DFS visits each node once: O(n).
- Copying a valid path takes up to O(h).
- In the worst case, there can be O(n) valid paths.
For a skewed tree, worst-case time is O(n²).


## GFG vs LEETCODE
Feature	            GFG	                LeetCode 113
Traversal	        Preorder DFS	    Preorder DFS
Technique	        Backtracking	    Backtracking
Path endpoint	    Any node	        Leaf node only
Sum handling	    Remaining sum	    Remaining sum
Data structure	    ArrayList	        ArrayList

 */


package BinaryTrees;
import java.util.ArrayList;
import java.util.List;

//public class PathsFromRootWithSum {
//    //Approach(for gfg): DFS(Preorder Traversal) + Backtracking + Remaining Sum     [TC: O(n²), AS: O(h)]       [Key concept: Maintain current path and remaining target sum]
//    public ArrayList<ArrayList<Integer>> printPaths(Node root, int sum) {
//        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();                 // Stores all paths whose sum equals the target sum
//        ArrayList<Integer> arr = new ArrayList<>();                            // Stores the current root-to-node path
//        dfs(root, arr, ans, sum);                                              // Start DFS traversal
//        return ans;
//    }
//    private static void dfs(Node root, ArrayList<Integer> arr, ArrayList<ArrayList<Integer>> ans, int sum) {
//        if (root == null) return;                                              // Base case: If node is null, stop recursion
//        arr.add(root.data);                                                    // Add current node to the path
//        if (sum == root.data) ans.add(new ArrayList<>(arr));                   // If remaining sum equals current node's value, the current root-to-node path is a valid answer
//        if (root.left != null) dfs(root.left, arr, ans, sum - root.data);      // Search left subtree with updated remaining sum
//        if (root.right != null) dfs(root.right, arr, ans, sum - root.data);    // Search right subtree with updated remaining sum
//        arr.remove(arr.size() - 1);                                      // Backtracking: Remove current node before returning so that the parent can explore another path
//    }
//
//
//    //Approach(leetcode): DFS(Preorder Traversal) + Backtracking + Remaining Sum       [TC: O(n²), AS: O(h)]   =>Best
//    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
//        List<List<Integer>> ans = new ArrayList<>();                        // Stores all valid root-to-leaf paths
//        List<Integer> arr = new ArrayList<>();                              // Stores the current root-to-leaf path
//        dfs(root, arr, ans, targetSum);                                     // Start DFS traversal
//        return ans;
//    }
//    private static void dfs(TreeNode root, List<Integer> arr, List<List<Integer>> ans, int sum) {
//        if (root == null) return;                                           // Base case: Stop if current node is null      //Don't forget adding base case to avoid NullPointerException
//        arr.add(root.val);                                                  // Add current node to the current path
//        if (root.left == null && root.right == null && sum == root.val) {   // Check whether current node is a leaf. A valid path must end at a leaf AND have the target sum
//            ans.add(new ArrayList<>(arr));                                  // Store an independent copy of the valid path
//        }
//        dfs(root.left, arr, ans, sum - root.val);                           // Explore left subtree with updated remaining sum
//        dfs(root.right, arr, ans, sum - root.val);                          // Explore right subtree with updated remaining sum
//        arr.remove(arr.size() - 1);                                   // Backtracking: Remove current node before returning
//    }
//}
