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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(targetSum >= 0 && root == null) return false;
        return helper(root, targetSum, false, 0);
    }
    public boolean helper(TreeNode root, int targetSum, boolean temp, int sum){
        if(root == null){
            return false;
        }
        sum = sum + root.val;
        if(root.left == null && root.right == null){
            return targetSum == sum;
        }
       
        boolean temp1 = helper(root.left, targetSum, temp, sum);
        boolean temp2 = helper(root.right, targetSum, temp, sum);
        return temp1 || temp2 || temp;
    }
}