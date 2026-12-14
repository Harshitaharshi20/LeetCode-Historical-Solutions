import java.util.*;

class Solution {
    private List<List<Integer>> adj;
    private int[] weight;
    private int[] down;
    private int[] ans;

    public int[] maxSubgraphScore(int n, int[][] edges, int[] good) {
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        weight = new int[n];
        for (int i = 0; i < n; i++) {
            weight[i] = (good[i] == 1) ? 1 : -1;
        }

        down = new int[n];
        ans = new int[n];

        // Pass 1: Compute max subgraph score within each node's subtree
        dfsDown(0, -1);

        // Pass 2: Reroot to propagate parent contributions to children
        ans[0] = down[0];
        dfsUp(0, -1);

        return ans;
    }

    private void dfsDown(int u, int parent) {
        down[u] = weight[u];
        for (int v : adj.get(u)) {
            if (v == parent) continue;
            dfsDown(v, u);
            if (down[v] > 0) {
                down[u] += down[v];
            }
        }
    }

    private void dfsUp(int u, int parent) {
        for (int v : adj.get(u)) {
            if (v == parent) continue;
            // Remove v's contribution from u's total score to get the score outside v's subtree
            int withoutV = ans[u] - Math.max(0, down[v]);
            ans[v] = down[v] + Math.max(0, withoutV);
            dfsUp(v, u);
        }
    }
}