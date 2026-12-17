
class Solution {
    public boolean isBalanced(TreeNode root) {
        if (root == null) {
            return true;
        }

        boolean la = isBalanced(root.left);

        boolean ra = isBalanced(root.right);

        int lh = height(root.left);
        int rh = height(root.right);

        boolean self = Math.abs(lh - rh) <= 1;

        return self && la && ra;

    }

    public int height(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = height(root.left);
        int right = height(root.right);

        return 1 + Math.max(left, right);
    }

}