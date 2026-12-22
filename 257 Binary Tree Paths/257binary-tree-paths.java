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
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> paths = new ArrayList<>();
        if (root == null) {
            return paths;
        }
        dfs(root, String.valueOf(root.val), paths);
        return paths;
    }

    private void dfs(TreeNode node, String currentPath, List<String> paths) {
        if (node.left == null && node.right == null) {
            paths.add(currentPath);
            return;
        }
        if (node.left != null) {
            dfs(node.left, currentPath + "->" + node.left.val, paths);
        }
        if (node.right != null) {
            dfs(node.right, currentPath + "->" + node.right.val, paths);
        }
    }
}