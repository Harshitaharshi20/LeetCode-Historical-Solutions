import java.util.*;

class Solution {
    private List<List<Integer>> adj;
    private int[] parent, depth, heavy, head, pos;
    private int curPos;
    private int[] tree;
    private int[] nodeVal;
    private int n;

    private int dfs(int v, int p, int d) {
        parent[v] = p;
        depth[v] = d;
        int size = 1;
        int maxSubtree = 0;
        for (int u : adj.get(v)) {
            if (u != p) {
                int subtree = dfs(u, v, d + 1);
                size += subtree;
                if (subtree > maxSubtree) {
                    maxSubtree = subtree;
                    heavy[v] = u;
                }
            }
        }
        return size;
    }

    private void decompose(int v, int h) {
        head[v] = h;
        pos[v] = curPos++;
        if (heavy[v] != -1) {
            decompose(heavy[v], h);
        }
        for (int u : adj.get(v)) {
            if (u != parent[v] && u != heavy[v]) {
                decompose(u, u);
            }
        }
    }

    private void buildTree(int node, int start, int end) {
        if (start == end) {
            return;
        }
        int mid = (start + end) / 2;
        buildTree(2 * node, start, mid);
        buildTree(2 * node + 1, mid + 1, end);
    }

    private void updateTree(int node, int start, int end, int idx, int val) {
        if (start == end) {
            tree[node] = val;
            return;
        }
        int mid = (start + end) / 2;
        if (start <= idx && idx <= mid) {
            updateTree(2 * node, start, mid, idx, val);
        } else {
            updateTree(2 * node + 1, mid + 1, end, idx, val);
        }
        tree[node] = tree[2 * node] ^ tree[2 * node + 1];
    }

    private int queryTree(int node, int start, int end, int l, int r) {
        if (r < start || end < l) {
            return 0;
        }
        if (l <= start && end <= r) {
            return tree[node];
        }
        int mid = (start + end) / 2;
        return queryTree(2 * node, start, mid, l, r) ^ queryTree(2 * node + 1, mid + 1, end, l, r);
    }

    private int queryPath(int u, int v) {
        int res = 0;
        while (head[u] != head[v]) {
            if (depth[head[u]] > depth[head[v]]) {
                int t = u; u = v; v = t;
            }
            res ^= queryTree(1, 0, n - 1, pos[head[v]], pos[v]);
            v = parent[head[v]];
        }
        if (depth[u] > depth[v]) {
            int t = u; u = v; v = t;
        }
        res ^= queryTree(1, 0, n - 1, pos[u], pos[v]);
        return res;
    }

    public List<Boolean> palindromePath(int n, int[][] edges, String s, String[] queries) {
        this.n = n;
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        parent = new int[n];
        depth = new int[n];
        heavy = new int[n];
        Arrays.fill(heavy, -1);
        head = new int[n];
        pos = new int[n];
        curPos = 0;

        dfs(0, -1, 0);
        decompose(0, 0);

        tree = new int[4 * n];
        nodeVal = new int[n];
        for (int i = 0; i < n; i++) {
            nodeVal[i] = 1 << (s.charAt(i) - 'a');
            updateTree(1, 0, n - 1, pos[i], nodeVal[i]);
        }

        List<Boolean> answer = new ArrayList<>();
        for (String q : queries) {
            String[] parts = q.split(" ");
            if (parts[0].equals("update")) {
                int u = Integer.parseInt(parts[1]);
                char c = parts[2].charAt(0);
                nodeVal[u] = 1 << (c - 'a');
                updateTree(1, 0, n - 1, pos[u], nodeVal[u]);
            } else {
                int u = Integer.parseInt(parts[1]);
                int v = Integer.parseInt(parts[2]);
                int mask = queryPath(u, v);
                answer.add((mask & (mask - 1)) == 0);
            }
        }
        return answer;
    }
}