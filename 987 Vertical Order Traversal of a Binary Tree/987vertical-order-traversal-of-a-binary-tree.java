import java.util.*;

class Solution {
    private static class NodeInfo {
        int row;
        int col;
        int val;

        NodeInfo(int row, int col, int val) {
            this.row = row;
            this.col = col;
            this.val = val;
        }
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<NodeInfo> nodeList = new ArrayList<>();
        
        dfs(root, 0, 0, nodeList);

        Collections.sort(nodeList, (a, b) -> {
            if (a.col != b.col) {
                return Integer.compare(a.col, b.col);
            } else if (a.row != b.row) {
                return Integer.compare(a.row, b.row);
            } else {
                return Integer.compare(a.val, b.val);
            }
        });
        
        List<List<Integer>> result = new ArrayList<>();
        if (nodeList.isEmpty()) {
            return result;
        }

        int currentCol = Integer.MIN_VALUE;
        List<Integer> currentColList = null;

        for (NodeInfo node : nodeList) {
            if (node.col != currentCol) {
                currentCol = node.col;
                currentColList = new ArrayList<>();
                result.add(currentColList);
            }
            currentColList.add(node.val);
        }

        return result;
    }

    private void dfs(TreeNode node, int row, int col, List<NodeInfo> nodeList) {
        if (node == null) {
            return;
        }
        nodeList.add(new NodeInfo(row, col, node.val));
        dfs(node.left, row + 1, col - 1, nodeList);
        dfs(node.right, row + 1, col + 1, nodeList);
    }
}