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
    private int maxi = 0;
    public int height(TreeNode root){
        if(root == null) return 0;
        int left_height = height(root.left);
        int right_height = height(root.right);
        return Math.max(left_height ,right_height) + 1;
    }
    public int diameterOfBinaryTree(TreeNode root) {
        if(root == null)return 0;
        int left_height = height(root.left);
        int right_height = height(root.right);
        maxi = Math.max(left_height+ right_height, maxi);
        diameterOfBinaryTree(root.left);
        diameterOfBinaryTree(root.right);
        return maxi;
    }
}
