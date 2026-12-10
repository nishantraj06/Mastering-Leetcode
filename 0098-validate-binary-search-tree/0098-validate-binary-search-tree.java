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
    TreeNode prev = null;
    public boolean help(TreeNode root  ){
        if(root == null) return true;
        boolean left = help(root.left);
        if(prev == null) prev = root;
        else{
            if(prev.val >= root.val){
                return false;
            }
            prev = root;
        }
        boolean right =help(root.right);
        return left && right;

    }
    public boolean isValidBST(TreeNode root) {
        boolean ans = help(root);
        prev = null; 
        return ans;
    }
}