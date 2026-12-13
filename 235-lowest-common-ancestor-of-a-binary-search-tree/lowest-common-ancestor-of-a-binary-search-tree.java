/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    TreeNode res;

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        res = null;
        lcaBst(root, p, q);
        return res;
    }

    public int lcaBst(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null)
            return 0;

        int left = 0;
        if (p.val < root.val || q.val < root.val) {
            left = lcaBst(root.left, p, q);
        }
        int right = 0;
        if (p.val > root.val || q.val > root.val) {
            right = lcaBst(root.right, p, q);
        }

        int self = 0;
        if(root == p || root == q){
            self++;
        }

        int total = self + left + right;
        if(total == 2 && res == null){
            res = root;
        }

        return total;
    }
}