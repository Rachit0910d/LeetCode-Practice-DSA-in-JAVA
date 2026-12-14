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
    Stack<TreeNode> st;
    public int kthSmallest(TreeNode root, int k) {
        st = new Stack<>();
        TreeNode t = root;

        while (t != null) {
            st.push(t);
            t = t.left;
        }
        TreeNode kthSmall = null;
        for (int i = 0; i < k; i++) {
            kthSmall = getSmall();
        }

        return kthSmall.val;
    }

    public TreeNode getSmall() {
        TreeNode small = st.pop();
        TreeNode rightChild = small.right;

        while (rightChild != null) {
            st.push(rightChild);
            rightChild = rightChild.left;

        }

        return small;
    }
}