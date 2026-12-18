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
        helper(root.left);
        return isSameTree(root.right, root.left);
    }
    public boolean isSameTree(TreeNode r1, TreeNode r2) {
        if(r1 == null && r2 == null) return true;
        else if(r1 != null && r2 == null) return false;
        else if(r1 == null && r2 != null) return false;
        boolean temp = true;
        if(r1.val != r2.val) temp = false;
        boolean temp1 = isSameTree(r1.left, r2.left);
        boolean temp2 = isSameTree(r1.right, r2.right);
        return temp1 && temp2 && temp;
    }
    public void helper(TreeNode root){
        if(root == null) return;
        if(root.left != null && root.right != null){
            TreeNode temp = root.left;
            root.left = root.right;
            root.right = temp;
        }

        else if(root.left != null && root.right == null){
            root.right = root.left;
            root.left = null;
        }

        else if(root.left == null && root.right != null){
            root.left = root.right;
            root.right = null;
        }

        helper(root.left);
        helper(root.right);
    }
}