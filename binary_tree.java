/**

link-  https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/

 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

 /* divyanshu's important thinking for-
 array questions  -

 like tree representation in array
 array index 0, 1,2, 3,4,5, 6
 value-      0,-1,1,-2,0,0, 2
 
 */
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {

        // for(int i=0;i<)
        int[] arr=new int[size];
        arr[0]=0;
        f(0 ,arr);
        // int dign=0;
// max - the max number of root array . max- it is one of the root[i]
        for(int i=0;i<=max;i++){
            mapping[root[i]]=arr[i];
        }
    }
    f( int sign,int[] arr){
        if(2*sign+2<arr.length){

        }
        arr[2*sign+1]=arr[sign]-1;
        arr[2*sign+2]=arr[sign]+1;
        f(sign+1,arr);
        f(sign+2,arr);
    }
}
/*


my task is to slove- leetcode
1361. Validate Binary Tree Nodes (Medium — Free): Given n and two arrays leftChild[] and rightChild[] instead of TreeNode objects; validate whether they form one valid binary tree.https://leetcode.com/problems/validate-binary-tree-nodes/

1104. Path In Zigzag Labelled Binary Tree (Medium — Free): Uses the exact array-style complete binary tree indexing (parent = label / 2, children 2*i and 2*i + 1) with alternating row directions.https://leetcode.com/problems/path-in-zigzag-labelled-binary-tree/

2196. Create Binary Tree From Descriptions (Medium — Free): The tree is given purely as a 2D array descriptions[i] = [parent, child, isLeft].https://leetcode.com/problems/create-binary-tree-from-descriptions/

331. Verify Preorder Serialization of a Binary Tree (Medium — Free): Given only a comma-separated preorder array/string with # for null—you must verify the tree without building TreeNode objects.https://leetcode.com/problems/verify-preorder-serialization-of-a-binary-tree/

666. Path Sum IV (Medium — LeetCode Premium): The closest match to your 2*i + 1 / 2*i + 2 array formula—the entire binary tree is passed as a single int[] array encoding (depth, position, value).https://leetcode.com/problems/path-sum-iv/

*/
