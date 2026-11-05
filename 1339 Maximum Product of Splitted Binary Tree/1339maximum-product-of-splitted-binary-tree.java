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
    private long totalSum = 0;
    private long maxProductVal = 0;

    public int maxProduct(TreeNode root) {
        // Step 1: Calculate the total sum of the tree
        totalSum = getTreeSum(root);

        // Step 2: Calculate subtree sums and find the maximum product
        calculateSubtreeSums(root);

        // Step 3: Return result modulo 10^9 + 7
        return (int) (maxProductVal % 1_000_000_007);
    }

    private long getTreeSum(TreeNode node) {
        if (node == null) return 0;
        return node.val + getTreeSum(node.left) + getTreeSum(node.right);
    }

    private long calculateSubtreeSums(TreeNode node) {
        if (node == null) return 0;

        long leftSum = calculateSubtreeSums(node.left);
        long rightSum = calculateSubtreeSums(node.right);
        long currentSubtreeSum = node.val + leftSum + rightSum;

        // Calculate product if we remove the edge above this subtree
        long currentProduct = currentSubtreeSum * (totalSum - currentSubtreeSum);
        maxProductVal = Math.max(maxProductVal, currentProduct);

        return currentSubtreeSum;
    }
}