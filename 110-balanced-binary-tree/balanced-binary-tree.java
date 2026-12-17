
class Solution {
    class Pair3 {
        int height;
        boolean isTrue;

        public Pair3(int height, boolean isTrue) {
            this.height = height;
            this.isTrue = isTrue;
        }
    }

    public boolean isBalanced(TreeNode root) {
        Pair3 ans = isBalancedTree(root);
        return ans.isTrue;
    }

    Pair3 isBalancedTree(TreeNode root){
        if(root == null){
            return new Pair3(0, true);
        }

        Pair3 lo = isBalancedTree(root.left);
        Pair3 ro = isBalancedTree(root.right);

        int height = 1 + Math.max(lo.height, ro.height);

        boolean self = Math.abs(lo.height - ro.height) <= 1;

        Pair3 ans = new Pair3(height, self && ro.isTrue && lo.isTrue);
        if(self){
            return ans;
        }

        ans.isTrue = false;

        return ans;
    }

}