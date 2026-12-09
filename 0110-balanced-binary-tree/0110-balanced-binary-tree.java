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
    static boolean status = true;
    public int maxDepth(TreeNode root) {
       if(root == null) return 0;
        int left = maxDepth(root.left)+1;
        int right = maxDepth(root.right)+1;
        int ans = Math.abs(left - right);
       
         if(ans != 0 && ans != 1){
            status = false;
         }
         // System.out.println(root.val + " "+ans+" "+status);
         return Math.max(left,right);
    }
    public boolean isBalanced(TreeNode root) {
       
        int a = maxDepth(root);
        boolean cur = status;
        status = true;
        return cur;

    }
}