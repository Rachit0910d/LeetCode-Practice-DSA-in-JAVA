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
 HashMap<Integer, Integer> map;
    int idx = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        map = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        return buildingTree(preorder, 0, inorder.length - 1);
    }

    public TreeNode buildingTree(int[] pre, int l, int h) {
        if (l > h) {
            return null;
        }
        TreeNode root = new TreeNode();
        root.val = pre[idx];
        idx++;

        int id = map.get(root.val);

        root.left = buildingTree(pre, l, id - 1);
        root.right = buildingTree(pre, id + 1, h);

        return root;
    }
}