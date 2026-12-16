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
    public boolean isSymmetric(TreeNode root) {
        Queue<TreeNode> lq = new  LinkedList<>();
        Queue<TreeNode> rq = new  LinkedList<>();
        if(root==null){
            return true;   
        }
        lq.add(root.left);
        rq.add(root.right);
        while(!lq.isEmpty() && !lq.isEmpty()){
            TreeNode lnode= lq.poll();
            TreeNode rnode= rq.poll();
            if(lnode==null && rnode==null) 
                continue;
            if(lnode==null || rnode==null) 
                return false;
            if(lnode.val!=rnode.val) 
                return false;
            lq.add(lnode.left);
            lq.add(lnode.right);
            rq.add(rnode.right);
            rq.add(rnode.left);     
        }
        return true;      
    }
}