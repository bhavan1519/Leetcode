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
    private int maxEdges=0;
    public int longestUnivaluePath(TreeNode root) {
        dfs(root);
        return maxEdges;
    }
    private int dfs(TreeNode node){
        if(node==null){
            return 0;
        }
        int leftSubTree = dfs(node.left);
        int rightSubTree = dfs(node.right);
        int leftPath = 0;
        int rightPath = 0;
        if(node.left!=null && node.left.val==node.val){
            leftPath = leftSubTree+1;
        }
        if(node.right!=null && node.right.val==node.val){
            rightPath = rightSubTree+1;
        }
        maxEdges = Math.max(maxEdges,leftPath+rightPath);
        return Math.max(leftPath,rightPath);
    }
}