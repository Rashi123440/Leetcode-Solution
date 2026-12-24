/**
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
class Solution {
    public boolean isSymmetric(TreeNode root) {
        return root==null || isSymmetricheck(root.left , root.right);
        
    }
    private boolean isSymmetricheck(TreeNode left , TreeNode right){
        if(left == null && right==null){
            return true;
        }
        if(left == null || right==null){
            return false;
        }
        if(left.val!=right.val){
            return false;
        }
        return isSymmetricheck(left.left , right.right)&& isSymmetricheck(left.right ,right.left);
    }
}