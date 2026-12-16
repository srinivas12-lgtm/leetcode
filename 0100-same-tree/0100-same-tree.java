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
    public boolean isSameTree(TreeNode p, TreeNode q) {

        Queue<TreeNode> q1 = new LinkedList<>();
        Queue<TreeNode> q2 = new LinkedList<>();

        if (p == null && q == null) {
            return true;
        }

        if (p == null || q == null) {
            return false;
        }

        q1.add(p);
        q2.add(q);

        while (!q1.isEmpty()) {
            TreeNode pnode = q1.poll();
            TreeNode qnode = q2.poll();
            if (pnode.val != qnode.val) {
                return false;
            }
            if (pnode.left == null && qnode.left != null ||
                pnode.left != null && qnode.left == null) {
                return false;
            }
            if (pnode.right == null && qnode.right != null ||
                pnode.right != null && qnode.right == null) {
                return false;
            }

            if (pnode.left != null) {
                q1.add(pnode.left);
                q2.add(qnode.left);
            }

            if (pnode.right != null) {
                q1.add(pnode.right);
                q2.add(qnode.right);
            }
        }

        return true;
    }
}
