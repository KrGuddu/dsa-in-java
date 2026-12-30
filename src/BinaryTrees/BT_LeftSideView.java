//Tips: https://leetcode.com/discuss/post/1733771/different-type-of-view-in-binary-tree-by-qk1d/


//package BinaryTrees;
//import java.util.ArrayList;
//
//public class BT_LeftSideView {
//    public ArrayList<Integer> leftView(Node root) {
//        ArrayList<Integer> ans = new ArrayList<>();
//        view(root, 0, ans);
//        return ans;
//    }
//    //Approach1: DFS + Preorder Traversal (Root → right → Left)         [TC: O(N), SC: O(H)]
//    private void view(Node root, int level, ArrayList<Integer> ans) {
//        if(root==null) return;
//        if(level>=ans.size()) ans.add(root.data);
//        else ans.set(level, root.data);
//        view(root.right, level+1, ans);     //IMPORTANT: right first, then left
//        view(root.left, level+1, ans);
//    }
//
//    //Or, Approach2: DFS + Preorder Traversal (Root → Left → Right)         [TC: O(N), SC: O(H)]    =>Best b/q it avoid unnecessary overwriting
////     private void view(Node root, int level, ArrayList<Integer> ans) {
////         if(root==null) return;
////         if(level>=ans.size()) ans.add(root.data);
////         view(root.left, level+1, ans);      //IMPORTANT: if left first, then right so there are no need to set the ans array (i.e. ans.set()).
////         view(root.right, level+1, ans);
////     }
//}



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