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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(root == null) return false;

        if(isSameTree(root, subRoot)){
            return true;
        }

        boolean l = isSubtree(root.left, subRoot);
        boolean r =isSubtree(root.right, subRoot);

        return l || r;
    }

    public boolean isSameTree(TreeNode root, TreeNode subRoot){
        if(root == null && subRoot == null) return true;
        if(root == null && subRoot != null) return false;
        if(root != null && subRoot == null) return false;

        if(root.val != subRoot.val) return false;
        boolean l = isSameTree(root.left, subRoot.left);
        boolean r = isSameTree(root.right, subRoot.right);
        return l && r;
    }
}