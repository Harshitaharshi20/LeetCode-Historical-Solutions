import java.util.ArrayList;
import java.util.List;

class Solution {
    private long totalFuel = 0;
    private int seatCapacity;

    public long minimumFuelCost(int[][] roads, int seats) {
        int n = roads.length + 1;
        seatCapacity = seats;

        // Build the adjacency list for the tree
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] road : roads) {
            adj.get(road[0]).add(road[1]);
            adj.get(road[1]).add(road[0]);
        }

        // Start DFS traversal from the capital (node 0)
        dfs(0, -1, adj);
        return totalFuel;
    }

    private long dfs(int curr, int parent, List<List<Integer>> adj) {
        long representatives = 1; // Count the representative of the current city

        for (int neighbor : adj.get(curr)) {
            if (neighbor != parent) {
                // Add representatives from child subtrees
                representatives += dfs(neighbor, curr, adj);
            }
        }

        // If current node is not the capital, add fuel required to travel to its parent
        if (curr != 0) {
            // Number of cars needed = ceil(representatives / seats)
            long cars = (representatives + seatCapacity - 1) / seatCapacity;
            totalFuel += cars;
        }

        return representatives;
    }
}