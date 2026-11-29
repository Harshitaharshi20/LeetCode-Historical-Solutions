class Solution {
    private static class UnionFind {
        private final int[] parent;
        private final int[] rank;

        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return false;
            }
            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
            return true;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        UnionFind uf = new UnionFind(n);
        boolean[] result = new boolean[requests.length];

        for (int j = 0; j < requests.length; j++) {
            int u = requests[j][0];
            int v = requests[j][1];

            int rootU = uf.find(u);
            int rootV = uf.find(v);

            if (rootU == rootV) {
                result[j] = true;
                continue;
            }

            boolean canMerge = true;
            for (int[] res : restrictions) {
                int rootX = uf.find(res[0]);
                int rootY = uf.find(res[1]);

                if ((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)) {
                    canMerge = false;
                    break;
                }
            }

            if (canMerge) {
                uf.union(rootU, rootV);
                result[j] = true;
            } else {
                result[j] = false;
            }
        }

        return result;
    }
}