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
    private boolean ans = false;
    public boolean isSameTree(TreeNode root, TreeNode subRoot){
        if(root == null && subRoot == null)return true;
        if(root == null || subRoot == null || root.val != subRoot.val)return false;
        return isSameTree(root.left, subRoot.left) && isSameTree(root.right, subRoot.right);
    }
    private boolean preOrder(TreeNode root , TreeNode subRoot){
        if(isSameTree(root, subRoot) == true){
            ans = true;
            return true;}
        if(root == null)return true;
        preOrder(root.left, subRoot);
        preOrder(root.right, subRoot);
        return ans;
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        preOrder(root, subRoot);
        return ans;
    }
}
