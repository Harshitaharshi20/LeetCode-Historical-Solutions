class Solution {
    private static final int NEEDS_CAMERA = 0;
    private static final int HAS_CAMERA = 1;
    private static final int COVERED = 2;

    private int cameras = 0;

    public int minCameraCover(TreeNode root) {
        if (dfs(root) == NEEDS_CAMERA) {
            cameras++;
        }
        return cameras;
    }

    private int dfs(TreeNode node) {
        if (node == null) {
            return COVERED;
        }

        int left = dfs(node.left);
        int right = dfs(node.right);
        if (left == NEEDS_CAMERA || right == NEEDS_CAMERA) {
            cameras++;
            return HAS_CAMERA;
        }
        if (left == HAS_CAMERA || right == HAS_CAMERA) {
            return COVERED;
        }
        return NEEDS_CAMERA;
    }
}