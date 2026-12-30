/* Approach1: DFS + Preorder Traversal (Root → Left → Right)
- har level par rightmost node ka value store hota hai.

## Solution: DFS mein LEFT se RIGHT jao aur har level par last visited node ko answer mein rakho. Wahi Right View ban jayega.
## Or, Optimized: Pahle direct right jayege then jarurat parne par left jayege.


## Dry Run (Approach1)
Example:
          1
         / \
        2   3
       / \   \
      4   5   6
           \
            7


DFS traversal order: 1 → 2 → 4 → 5 → 7 → 3 → 6

Node	    Level	    Operation	                ans
1	        0	        Add 1	                    [1]
2	        1	        Add 2	                    [1, 2]
4	        2	        Add 4	                    [1, 2, 4]
5	        2	        Overwrite 4 with 5	        [1, 2, 5]
7	        3	        Add 7	                    [1, 2, 5, 7]
3	        1	        Overwrite 2 with 3	        [1, 3, 5, 7]
6	        2	        Overwrite 5 with 6	        [1, 3, 6, 7]

Final Right View: 1 → 3 → 6 → 7

Complexity
- TC: O(N) : Every node is visited exactly once.
- SC: O(H) : Recursive call stack, where H is tree height. Answer array takes additional O(H).


## For Right Side View: Agar left-side-view ki two calls ka order reverse kar do:
view(root.right, level+1, ans);
view(root.left, level+1, ans);

Toh same logic se Left View mil jayega, kyunki ab leftmost node last mein overwrite nahi hoga; right-first traversal mein pehla node hi store hoga, aur overwrite ki zaroorat nahi padegi.


## Actually,
- Right View: left-first traversal + overwrite
Or, Right View: right-first traversal + first-node-only

- Left View: right-first traversal + overwrite
Or, Left View: left-first traversal + first-node-only

 */


//package BinaryTrees;
//import java.util.ArrayList;
//
//public class BT_RightSideView {
//    //Approach1: DFS + Preorder Traversal (Root → Left → Right)         [TC: O(N), SC: O(H)]
//    //Iss code mein left ko pehle traverse kar rahe hai aur right ko baad mein. Isliye same level par rightmost node milne par purana answer overwrite hota hai.
//    public ArrayList<Integer> rightView(Node root) {
//        ArrayList<Integer> ans = new ArrayList<>();
//        view(root, 0, ans);                      // Start DFS from root at level 0.
//        return ans;                                   // Contains rightmost node of every level.
//    }
//    private void view(Node root, int level, ArrayList<Integer> ans) {
//        if(root == null) return;                      // No node to process.
//        if(level >= ans.size()) ans.add(root.data);   // If this is the first node encountered at this level, add its value to the answer.
//        else ans.set(level, root.data);               // Otherwise, overwrite the existing value. Since DFS visits left first and right later, the rightmost node will finally remain at this level.
//        view(root.left, level+1, ans);          // First visit the left subtree.
//        view(root.right, level+1, ans);         // Then visit the right subtree. Right-side nodes overwrite left-side nodes at the same level.
//    }
//
//
//    //Approach2 (Optimized): DFS + Preorder Traversal (Root → Right → Left DFS)     [TC: O(N), SC: O(H)]    =>Recommended
//    //Left → Right me same level ke nodes multiple times ans.set() kar sakta hai. Isse avoid karne ke liye pehle right subtree visit karo, fir jarurat parne par left subtree visit karege. So, isme ans.set() ki zaroorat nahi padti.
////     private void view(Node root, int level, ArrayList<Integer> ans) {
////         if(root == null) return;
////         if(level == ans.size()) ans.add(root.data);     // Add only the first node encountered at each level. Because right subtree is visited first, this node is the rightmost visible node.
////         view(root.right, level + 1, ans);               // Visit right subtree first.
////         view(root.left, level + 1, ans);                // Visit left subtree only if needed.
////     }
//}



/* Solution Explanation:-
Isme root to left travel karege and current node ko array ke under store karte jayege and jab leaf par pahuch jayege to tree ke right node par travel karege and current level ki node ko overwrite kar denge
(ex: iss example me traversal parent root 1 se start hogi and leaf node tak jayegi jisse hamara array [1, 2, 4, 8, 9] ho jayega then traversal leaf se return hokar right node par traversal karega jisse right node 5, apne level(jo ki 2nd level par hai) ki left node 4 ko overwrite kar dega. Similarly, 6 karega 8 ko then 7 karega 6 ko and 3 karega 2 ko).
So final array me [1, 3, 5, 7, 9] hoga jo ki mera answer hoga.

Ex:-
          1
         / \
        2   3
       / \
      4   5
     /   / \
    8   6   7
   /
  9

 */


/* Binary Tree ke 4 main views hote hain:
1. Left View: Tree ko left side se dekhne par har level ka leftmost node. Example: [1, 2, 4, 7]
2. Right View: Tree ko right side se dekhne par har level ka rightmost node. Example: [1, 3, 6, 7]
3. Top View: Tree ko top se dekhne par har horizontal distance par topmost node.
4. Bottom View: Tree ko bottom se dekhne par har horizontal distance par bottommost node.

# DSA Preparation: Recommended order
Order	    Problem	            Main concept
1	        Left View	        DFS / BFS
2	        Right View	        DFS / BFS
3	        Top View	        BFS + Horizontal Distance
4	        Bottom View	        BFS + Horizontal Distance

Important: Left View aur Right View me Level-based DFS/BFS use hota hai, jabki Top View aur Bottom View me Horizontal Distance (HD) important hota hai.
 */