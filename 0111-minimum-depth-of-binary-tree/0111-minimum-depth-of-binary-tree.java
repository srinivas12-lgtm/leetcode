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
    public int minDepth(TreeNode root) {
         Queue<TreeNode> q=new LinkedList<>();
        if(root==null){
            return 0;
        }
        int minl=1;
        q.add(root);
        while(!q.isEmpty()){
            int s=q.size();
            int flag=0;
            for(int i=0;i<s;i++){
                TreeNode current = q.poll();
                if(current.left == null && current.right == null) {
                    return minl;
                }
                if(current.left!=null){
                    q.add(current.left);
                }
                if(current.right!=null){
                    q.add(current.right);

                }
            }
            minl++;
        }
        return minl;
    }
}