/* Approach (Leetcode): DFS + Recursion + Backtracking (Path Tracking using ArrayList)

## Question kya keh raha hai?
Humein binary tree diya hai. Humein root se lekar har leaf node tak ke paths find karne hain aur unhe String format mein return karna hai.
Example:
          1
         / \
        2   3
         \
          5


Output: ["1->2->5", "1->3"]
Yaani:
- Path 1: 1 → 2 → 5
- Path 2: 1 → 3


## Summary
Humein root se lekar har leaf node tak ke saare possible paths find karne hain. Iske liye hum DFS + Recursion use karenge. Hum har visited node ko ek ArrayList (arr) mein add karte rahenge. Jaise hi leaf node par pahunchte hain, current path ko String mein convert karke answer list (ans) mein save kar denge. Uske baad Backtracking ki help se current node ko arr se remove kar denge, taaki doosre path ko independently explore kar sakein.
Main concept: Explore → Save Path at Leaf → Backtrack → Explore Next Path.

Step 1: Root (1) par pahunche
arr = [1]
ans = []

Ab do raste hain: 2 aur 3.

Step 2: Left path (2) choose kiya
arr = [1, 2]
ans = []

Ab 2 ka right child 5 hai.

Step 3: Node 5 par pahunche
arr = [1, 2, 5]

5 ek leaf node hai. Matlab destination mil gaya!

Ab current path ko String mein convert karke ans mein save kar do.
ans.add(String.join("->", arr));


Result: ans = ["1->2->5"]

Step 4: Ab wapas 2 par aao (Backtracking)
5 ka kaam complete ho gaya. Ab notebook se 5 remove kar do.

arr.remove(arr.size() - 1);
arr = [1, 2]

Ab 2 ka doosra child nahi hai. Wapas 1 par aao aur 2 ko remove karo.
arr = [1]


Step 5: Ab right path (3) choose karo
arr = [1, 3]

3 ek leaf node hai.

Path save karo:
ans = ["1->2->5", "1->3"]

Ab final answer mil gaya!


### Complete Dry Run
Tree
        1
       / \
      2   3
       \
        5


Execution Tracker
Operation	        arr (Current Path)	        ans
Visit 1	            [1]	                        []
Visit 2	            [1, 2]	                    []
Visit 5	            [1, 2, 5]	                []
Save path	        [1, 2, 5]	                [1→2→5]
Remove 5	        [1, 2]	                    [1→2→5]
Remove 2	        [1]	                        [1→2→5]
Visit 3	            [1, 3]	                    [1→2→5]
Save path	        [1, 3]	                    [1→2→5, 1→3]
Remove 3	        [1]	                        [1→2→5, 1→3]
Remove 1	        []	                        [1→2→5, 1→3]

Final Output: ["1->2->5", "1->3"]


## Solution Steps
1. Create two lists: arr for current path and ans for all paths.
2. Use DFS to traverse the tree.
3. Add every visited node to arr.
4. If the current node is a leaf, convert arr into a String using String.join() and store it in ans.
5. Recursively explore left and right subtrees.
6. Remove the current node from arr using remove() (Backtracking).
7. Return ans.

## Complexity Analysis
Let N = number of nodes and H = height of tree.

Complexity	            Value
Time Complexity	        O(N × H)
Auxiliary Space	        O(H) for recursion + current path
Output Space	        O(N × H)

Time complexity mein H isliye aata hai kyunki har leaf path ko String mein convert karne mein maximum O(H) time lag sakta hai.


-----------------------------------------------------------------------
## Que: Sabse important: Backtracking kyun kar rahe hain?
Ye is question ka most important concept hai.

Imagine karo tumne left path explore kiya:
arr = [1, 2, 5]

Ab tum right path explore karne ja rahe ho.

Agar 5 aur 2 remove nahi karoge, toh right path galat ban jayega:
Wrong: [1, 2, 5, 3]
Correct: [1, 3]

Isliye: arr.remove(arr.size() - 1);

Har recursive call se wapas aate waqt current node remove karte hain.

Yaad rakho: Backtracking ka matlab hai current choice ka kaam complete hone ke baad us choice ko undo karna, taaki doosri choice independently explore ho sake.
 */


/* For GFG Solution:-

## Why list.addAll(arr)?
This is the most important difference from LC 257.
    ArrayList<Integer> list = new ArrayList<>();
    list.addAll(arr);
    ans.add(list);

Suppose: arr = [1, 2, 5]

We create a separate copy: list = [1, 2, 5]
Then: ans.add(list);
Now ans stores an independent list.

## Why not directly write ans.add(arr)?
Because arr is the same ArrayList being modified during backtracking.
If you directly add it, all saved paths would refer to the same changing list, resulting in incorrect output.


## Complexity
Let:
- N = Total number of nodes.
- K = Number of leaf nodes.
- H = Height of the tree.

Complexity	                    Value
Time Complexity	                O(N + K × H)
Auxiliary Space	                O(H)
Output Space	                O(K × H)
Total Space Complexity	        O(H + K × H)

Note: Total space mein recursion stack aur current path dono O(H) hain. Output mein K paths hain, each containing at most H nodes.
 */


/* LC 257 vs GFG
Point	            LC 257	                    GFG
Output	            List<String>	            ArrayList<ArrayList<Integer>>
Current path	    ArrayList<String>	        ArrayList<Integer>
Path format	        """1->2->5"""	            [1, 2, 5]
Save path	        String.join()	            list.addAll(arr)
Approach	        DFS + Backtracking	        DFS + Backtracking


Note: All thing same, Only the path storage/output format changes.
 */


//package BinaryTrees;
//import java.util.ArrayList;
//
////Approach(For Both): DFS + Recursion + Backtracking (Path Tracking using ArrayList)
//public class RootToLeafPaths {
//    //GFG (Root to Leaf Paths): https://www.geeksforgeeks.org/problems/root-to-leaf-paths/1
//    public ArrayList<ArrayList<Integer>> paths(Stacks.Node root) {
//        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();      // Stores all root-to-leaf paths
//        ArrayList<Integer> arr = new ArrayList<>();                 // Stores current path
//        dfs(root, arr, ans);
//        return ans;
//    }
//    private static void dfs(Stacks.Node root, ArrayList<Integer> arr, ArrayList<ArrayList<Integer>> ans) {
//        if (root == null) return;                           // If node is null, return.
//        arr.add(root.data);                                 // Add current node value to the path.
//
//        if (root.left == null && root.right == null) {      // If current node is a leaf, save the complete path.
//            ArrayList<Integer> list = new ArrayList<>();
//            list.addAll(arr);                               // Copy current path into a separate list.
//            ans.add(list);                                  // Store this path in the final answer.
//        }
//        dfs(root.left, arr, ans);                           // Explore left subtree.
//        dfs(root.right, arr, ans);                          // Explore right subtree.
//        arr.remove(arr.size() - 1);                   // Backtracking: Remove current node before returning.
//    }
//
//
//    //Leetcode 257. Binary Tree Paths
//    //Approach: DFS + Recursion + Backtracking (Path Tracking using ArrayList)      [(TC): O(N×H), (AS): O(H), OS: O(N×H)]  =>Check this complexity
//    public List<String> binaryTreePaths(TreeNode root) {
//        List<String> ans = new ArrayList<>();           // Stores all root-to-leaf paths
//        ArrayList<String> arr = new ArrayList<>();      // Stores current path
//        dfs(root, arr, ans);
//        return ans;
//    }
//    private void dfs(TreeNode root, ArrayList<String> arr, List<String> ans) {
//        if (root == null) return;                       // If node is null, no path exists.
//        arr.add(String.valueOf(root.val));              // Add current node to the path.
//
//        if (root.left == null && root.right == null) {  // If current node is a leaf, save the complete path.
//            ans.add(String.join("->", arr));
//        }
//        dfs(root.left, arr, ans);                       // Explore left subtree.
//        dfs(root.right, arr, ans);                      // Explore right subtree.
//        arr.remove(arr.size() - 1);               // Backtracking: Remove current node before returning so that other paths do not contain this node unnecessarily.
//    }
//}
