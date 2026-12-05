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
