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
    class Pair4{
        int height;
        int diameter;

        public Pair4(int height, int diameter){
            this.height = height;
            this.diameter = diameter;
        }
    }
    public int diameterOfBinaryTree(TreeNode root) {
        Pair4 ans = diameterCalc(root);
        return ans.diameter;
    }

    public Pair4 diameterCalc(TreeNode root){
        if(root == null){
            return new Pair4(0, 0);
        }

        Pair4 lo = diameterCalc(root.left);
        Pair4 ro = diameterCalc(root.right);

        int height = 1 + Math.max(lo.height, ro.height);

        int opt1 = lo.height + ro.height;
        int opt2 = lo.diameter;
        int opt3 = ro.diameter;

        int realDiam = Math.max(opt1, Math.max(opt2, opt3));

        Pair4 res = new Pair4(height, realDiam);
        return res;
    }
}