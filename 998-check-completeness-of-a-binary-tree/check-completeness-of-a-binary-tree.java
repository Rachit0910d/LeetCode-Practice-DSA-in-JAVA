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
    public boolean isCompleteTree(TreeNode root) {
        if(root == null){
            return true;
        }
        Queue<TreeNode> pendingNodes = new LinkedList<>();
        pendingNodes.add(root);
        boolean isComplete = false;

        while (!pendingNodes.isEmpty()) {
            TreeNode curr = pendingNodes.poll();

            if (curr == null) {
                isComplete = true;
            } else {
                if (isComplete) {
                    return false;
                }
                pendingNodes.add(curr.left);

                pendingNodes.add(curr.right);
            }

        }

        return true;
    }
}