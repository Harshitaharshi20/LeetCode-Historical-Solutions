import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Solution {
    public int largestIsland(int[][] grid) {
        int n = grid.length;
        Map<Integer, Integer> islandArea = new HashMap<>();
        int islandId = 2;
        int maxArea = 0;

        // Step 1: Mark all islands with unique IDs and compute their areas
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int area = dfs(grid, r, c, islandId);
                    islandArea.put(islandId, area);
                    maxArea = Math.max(maxArea, area);
                    islandId++;
                }
            }
        }

        // Directions for 4-directional traversal
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        // Step 2: Try changing each 0 to 1 and calculate the resulting island size
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    Set<Integer> neighboringIslands = new HashSet<>();
                    
                    for (int i = 0; i < 4; i++) {
                        int nr = r + dr[i];
                        int nc = c + dc[i];
                        if (nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] > 1) {
                            neighboringIslands.add(grid[nr][nc]);
                        }
                    }

                    int currentArea = 1; // The 0 being flipped to 1
                    for (int id : neighboringIslands) {
                        currentArea += islandArea.get(id);
                    }

                    maxArea = Math.max(maxArea, currentArea);
                }
            }
        }

        return maxArea;
    }

    private int dfs(int[][] grid, int r, int c, int islandId) {
        int n = grid.length;
        if (r < 0 || r >= n || c < 0 || c >= n || grid[r][c] != 1) {
            return 0;
        }

        grid[r][c] = islandId;
        int area = 1;

        area += dfs(grid, r + 1, c, islandId);
        area += dfs(grid, r - 1, c, islandId);
        area += dfs(grid, r, c + 1, islandId);
        area += dfs(grid, r, c - 1, islandId);

        return area;
    }
}