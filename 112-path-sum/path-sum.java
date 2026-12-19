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
        return pathSum(root, targetSum, 0);
    }
    public boolean pathSum(TreeNode root, int target, int sum ){
        if(root == null){
            return false;
        }
        sum += root.val;

        if(root.left == null && root.right == null){
            if(sum == target) return  true;
        }
        boolean left = pathSum(root.left, target, sum);
        boolean right = pathSum(root.right, target, sum);
        return left || right;
    }
}