import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> netOutDegree = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            netOutDegree.put(u, netOutDegree.getOrDefault(u, 0) + 1);
            netOutDegree.put(v, netOutDegree.getOrDefault(v, 0) - 1);
        }
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : netOutDegree.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        List<int[]> path = new ArrayList<>();
        dfs(start, adj, path);
        Collections.reverse(path);
        return path.toArray(new int[pairs.length][2]);
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> adj, List<int[]> path) {
        Deque<Integer> neighbors = adj.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.pollFirst();
            dfs(v, adj, path);
            path.add(new int[]{u, v});
        }
    }
}