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

    class NodeInfo {
        TreeNode node;
        long min;
        long max;

        NodeInfo(TreeNode node, long min, long max) {
            this.node = node;
            this.min = min;
            this.max = max;
        }
    }

    public boolean isValidBST(TreeNode root) {
        if (root == null) {
            return true;
        }

        Queue<NodeInfo> queue = new LinkedList<>();

        queue.offer(new NodeInfo(root, Long.MIN_VALUE, Long.MAX_VALUE));

        while (!queue.isEmpty()) {
            NodeInfo nodeInfo = queue.poll();
            TreeNode treeNode = nodeInfo.node;
            if (treeNode.val <= nodeInfo.min || treeNode.val >= nodeInfo.max) {
                return false;
            }

            if (treeNode.left != null) {
                queue.offer(new NodeInfo(treeNode.left, nodeInfo.min, treeNode.val));
            }
            if (treeNode.right != null) {
                queue.offer(new NodeInfo(treeNode.right, treeNode.val, nodeInfo.max));
            }

        }
        return true;
    }
}