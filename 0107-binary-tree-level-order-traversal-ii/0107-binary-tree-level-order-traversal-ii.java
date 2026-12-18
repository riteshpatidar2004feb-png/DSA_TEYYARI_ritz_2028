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
 class Pair{
    int level;
    TreeNode node;
    Pair(TreeNode node, int level){
        this.node = node;
        this.level = level;
    }
}
class Solution {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        if(root == null) return new ArrayList<>();
        List<List<Integer>> list = new ArrayList<>();
        List <Integer> temp = new ArrayList<>();
        Queue <Pair> q = new LinkedList<>();
        int level = 1;
        q.add(new Pair(root, 1));
        while(q.size() > 0){
            Pair front = q.remove();
            int lvl = front.level;
            if(lvl > level){
                list.add(new ArrayList<>(temp));
                temp.clear();
                level = lvl;
            }
            temp.add(front.node.val);
            if(front.node.left != null) q.add(new Pair(front.node.left, lvl+1));
            if(front.node.right != null) q.add(new Pair(front.node.right, lvl+1));
        }
        list.add(new ArrayList<>(temp));
        Collections.reverse(list);
        return list;
    }
}