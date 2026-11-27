import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a BST to a single string using preorder traversal.
    public String serialize(TreeNode root) {
        if (root == null) return "";
        StringBuilder sb = new StringBuilder();
        preorder(root, sb);
        return sb.toString();
    }

    private void preorder(TreeNode node, StringBuilder sb) {
        if (node == null) return;
        if (sb.length() > 0) sb.append(',');
        sb.append(node.val);
        preorder(node.left, sb);
        preorder(node.right, sb);
    }

    // Decodes your encoded data to a BST using valid (lower, upper) bounds.
    public TreeNode deserialize(String data) {
        if (data == null || data.isEmpty()) return null;
        String[] parts = data.split(",");
        Deque<Integer> queue = new ArrayDeque<>(parts.length);
        for (String part : parts) {
            queue.offer(Integer.parseInt(part));
        }
        return build(queue, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private TreeNode build(Deque<Integer> queue, int lower, int upper) {
        if (queue.isEmpty()) return null;
        int val = queue.peek();
        if (val < lower || val > upper) return null;

        queue.poll(); // Consume this node
        TreeNode root = new TreeNode(val);
        // Left subtree values must be <= root.val (using long/bounds carefully for duplicates)
        root.left = build(queue, lower, val);
        root.right = build(queue, val, upper);
        return root;
    }
}