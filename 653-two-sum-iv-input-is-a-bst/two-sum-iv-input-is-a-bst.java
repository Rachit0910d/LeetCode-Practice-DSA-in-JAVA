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
    Stack<TreeNode> asc;
    Stack<TreeNode> desc;

    public boolean findTarget(TreeNode root, int k) {
        asc = new Stack<>();
        desc = new Stack<>();
        TreeNode t = root;

        while(t != null){
            asc.push(t);
            t = t.left;
        }

        t = root;

        while( t != null){
            desc.push(t);
            t = t.right;
        }

        TreeNode s = getSmall();
        TreeNode e = getBig();

        while(s.val < e.val){
            if(s.val + e.val == k){
                return true;
            } else if(s.val + e.val < k){
                s = getSmall();
            } else{
                e = getBig();
            }
        }
        return false; 
    }

    public TreeNode getSmall() {
        TreeNode small = asc.pop();
        TreeNode rightChild = small.right;

        while (rightChild != null) {
            asc.push(rightChild);
            rightChild = rightChild.left;

        }

        return small;
    }

    public TreeNode getBig() {
        TreeNode big = desc.pop();
        TreeNode leftChild = big.left;

        while (leftChild != null) {
            desc.push(leftChild);
            leftChild = leftChild.right;
        }

        return big;
    }
}