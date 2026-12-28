/*
## What is the question asking?
LeetCode 100 asks you to check whether two binary trees are exactly the same.

Two trees are the same if:
1. Both trees have the same structure.
2. Corresponding nodes have the same values.
Example 1: Same trees
Tree P:          Tree Q:

    1                1
   / \              / \
  2   3            2   3


Output: true

Example 2: Different values
Tree P:          Tree Q:

    1                1
   /                  \
  2                    2


Output: false

Even though both contain values 1 and 2, their structures are different.


### Explanation of   [return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);]
Ans: && means both conditions must be true.
Means, Java uses short-circuit evaluation: if the left comparison returns false, the right comparison is not executed.


## Complexity Analysis
Let N = number of nodes (assuming both trees have the same number of nodes).

TC: O(N)	=> Each corresponding node is visited at most once.
AS: O(H)	=> Recursive call stack depends on tree height.
- Balanced tree: O(log N) auxiliary space.
- Skewed tree: O(N) auxiliary space.
 */


//package BinaryTrees;
//
//public class IdenticalTrees {
//    //Approach: DFS + Recursion     [TC: O(N), AS: O(H)]
//    public boolean isIdentical(Node r1, Node r2) {
//        if(r1==null && r2==null) return true;
//        if(r1==null || r2==null) return false;
//        if(r1.data != r2.data) return false;
////        if(!isIdentical(r1.left, r2.left)) return false;            //or, if(isIdentical(r1.left, r2.left)==false) return false;
////        if(!isIdentical(r1.right, r2.right)) return false;          //or, if(isIdentical(r1.right, r2.right)==false) return false;
////        return true;
//
//        return isIdentical(r1.left, r2.left) && isIdentical(r1.right, r2.right);        //or, In one line       => Best
//    }
//}
