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
        return checkSym(root.left, root.right);
    }

    public boolean checkSym(TreeNode leftChild, TreeNode rightChild){
        if(leftChild == null && rightChild == null) return true;
        if(leftChild != null && rightChild == null) return false;
        if(rightChild != null && leftChild == null) return false;

        if(rightChild.val != leftChild.val) return false;

        boolean l = checkSym(leftChild.left, rightChild.right);
        boolean r = checkSym(leftChild.right, rightChild.left);

        return l && r;
    }
}