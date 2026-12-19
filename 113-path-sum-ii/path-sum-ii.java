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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();

        return listPathSum(root, targetSum, new ArrayList<>(), ans, 0);
    }

    public List<List<Integer>> listPathSum(TreeNode root, int targetSum, List<Integer> diary, List<List<Integer>> ans, int sum){
        if(root == null){
            return ans;
        }

        sum += root.val;
        diary.add(root.val);
        System.out.println(diary);

        if(root.left == null && root.right == null){
            if(sum == targetSum){
                ans.add(new ArrayList<>(diary));
                
            }
        }

        listPathSum(root.left, targetSum, diary, ans, sum);

        listPathSum(root.right, targetSum, diary, ans, sum);
        int lVal = diary.remove(diary.size() - 1);
        sum -= lVal;

        return ans;
    }
}