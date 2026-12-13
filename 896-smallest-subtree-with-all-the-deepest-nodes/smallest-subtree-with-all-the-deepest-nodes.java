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
    class Pair {
        int height;
        TreeNode ans;

        Pair(int height, TreeNode ans) {
            this.height = height;
            this.ans = ans;
        }
    }

    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        Pair res = deepestNode(root);
        return res.ans;
    }

    Pair deepestNode(TreeNode root) {
        if (root == null) {
            return new Pair(0, null);
        }

        Pair left = deepestNode(root.left);
        Pair right = deepestNode(root.right);

        if (left.height > right.height) {
            return new Pair(left.height + 1, left.ans);
        } else if (left.height < right.height) {
            return new Pair(right.height + 1, right.ans);
        }
        return new Pair(left.height + 1, root);
    }
}