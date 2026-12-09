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

    TreeNode prev = null;

    public boolean isUnivalTree(TreeNode root) {

        if(root == null) {
            return true;
        }

        if(prev != null && prev.val != root.val) {
            return false;
        }

        prev = root;
        
        return isUnivalTree(root.left) && isUnivalTree(root.right);
    }
}