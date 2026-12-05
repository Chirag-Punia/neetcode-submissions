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
    public boolean ans = true;
    public int preorder(TreeNode p , TreeNode q){
        if(p == null && q == null)return 0;
        if(p == null && q != null){
            ans = false;
            return 0;}
        if(q == null && p != null){
            ans = false;
            return 0;}
        if(p.val != q.val)ans = false;
        preorder(p.left, q.left);
        preorder(p.right,q.right);
        return 0;
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        preorder(p,q);
        return ans;
    }
}
