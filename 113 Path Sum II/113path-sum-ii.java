import java.util.ArrayList;
import java.util.List;
class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(root, targetSum, new ArrayList<>(), result);
        return result;
    }

    private void dfs(TreeNode root, int targetSum, List<Integer> currentPath, List<List<Integer>> result) {
        if (root == null) {
            return;
        }

        currentPath.add(root.val);

        if (root.left == null && root.right == null && targetSum == root.val) {
            result.add(new ArrayList<>(currentPath)); 
        } else {
            dfs(root.left, targetSum - root.val, currentPath, result);
            dfs(root.right, targetSum - root.val, currentPath, result);
        }
        currentPath.remove(currentPath.size() - 1);
    }
}