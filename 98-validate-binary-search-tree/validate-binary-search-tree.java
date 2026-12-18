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
    public boolean isValidBST(TreeNode root) {
        ArrayList<Integer> ans = new ArrayList<>();
        validationCheck(root, ans);
        for (int i = 0; i < ans.size() - 1; i++) {
            if (ans.get(i) >= ans.get(i + 1)) {
                return false;
            }
        }
        return true;
    }

    void validationCheck(TreeNode root, ArrayList<Integer> ans) {
        if (root == null) {
            return;
        }

        validationCheck(root.left, ans);
        if (root != null)
            ans.add(root.val);
        validationCheck(root.right, ans);

        return;
    }
}