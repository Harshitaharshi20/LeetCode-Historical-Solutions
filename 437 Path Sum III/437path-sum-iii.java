import java.util.HashMap;
import java.util.Map;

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
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0L, 1);
        return dfs(root, 0L, (long) targetSum, prefixCount);
    }

    private int dfs(TreeNode node, long currSum, long target, Map<Long, Integer> prefixCount) {
        if (node == null) {
            return 0;
        }

        currSum += node.val;
        int paths = prefixCount.getOrDefault(currSum - target, 0);

        prefixCount.put(currSum, prefixCount.getOrDefault(currSum, 0) + 1);

        paths += dfs(node.left, currSum, target, prefixCount);
        paths += dfs(node.right, currSum, target, prefixCount);

        prefixCount.put(currSum, prefixCount.get(currSum) - 1);

        return paths;
    }
}