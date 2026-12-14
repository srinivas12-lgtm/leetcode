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
    public List<Integer> largestValues(TreeNode root) {
         List<Integer> result = new ArrayList<>();
         if(root==null){
             return result;
         }
         Queue<TreeNode> q = new LinkedList<>();
         q.offer(root);
         while(!q.isEmpty()){
             int size=q.size();
             int max=Integer.MIN_VALUE;
             for(int i=0;i<size;i++){
                 TreeNode currentnode= q.poll();
                 
                 if(currentnode.val>max){
                    max=currentnode.val;
                 }
                if(currentnode.left!=null)
                    q.offer(currentnode.left);
                if(currentnode.right!=null)
                    q.offer(currentnode.right);
             }
             result.add(max);
             
         }
         return result;
    }
}