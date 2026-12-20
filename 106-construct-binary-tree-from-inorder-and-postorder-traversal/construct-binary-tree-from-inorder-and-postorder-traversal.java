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
    HashMap<Integer, Integer> map2;
    int idx2;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        map2 = new HashMap<>();
        idx2 = postorder.length - 1;
        for (int i = 0; i < postorder.length; i++) {
            map2.put(inorder[i], i);
        }

        return buildingTree2(postorder, 0, postorder.length - 1);
    }

    public TreeNode buildingTree2(int[] post, int l, int h) {
        if (l > h) {
            return null;
        }
        TreeNode root = new TreeNode();
        root.val = post[idx2];
        idx2--;

        int id = map2.get(root.val);
        root.right = buildingTree2(post, id + 1, h);

        root.left = buildingTree2(post, l, id - 1);

        return root;
    }
}