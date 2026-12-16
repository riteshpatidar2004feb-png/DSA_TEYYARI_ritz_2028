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
}