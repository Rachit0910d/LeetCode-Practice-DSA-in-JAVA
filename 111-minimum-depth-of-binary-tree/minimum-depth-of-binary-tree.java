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
    public int minDepth(TreeNode root) {
        return depth(root, 0);
    }

    public int depth(TreeNode root, int ans){
        if(root == null){
            return 0;
        }

        int left = 1 + depth(root.left, ans);
        int right = 1 + depth(root.right, ans);

        if(root.left == null) return right;

        if(root.right == null) return left;

        return Math.min(left, right);
        
    }
}