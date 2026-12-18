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
    TreeNode g1F = null;
    TreeNode g1S = null;
    TreeNode g2F = null;
    TreeNode g2S = null;
    TreeNode prev2 = null;
    int count = 0;

    public void recoverTree(TreeNode root) {

        recovering(root);
        if (count == 1) {
            swap(g1F, g1S);
        } else {
            swap(g1F, g2S);
        }
    }

    public void swap(TreeNode a, TreeNode b) {
        int c = a.val;
        a.val = b.val;
        b.val = c;
    }

    void recovering(TreeNode root) {
        if (root == null) {
            return;
        }

        recovering(root.left);
        if (prev2 != null && prev2.val > root.val) {
            if (count == 0) {
                g1F = prev2;
                g1S = root;
                count++;
            } else {
                g2F = prev2;
                g2S = root;
                count++;
            }
        }
        prev2 = root;
        recovering(root.right);
    }
}