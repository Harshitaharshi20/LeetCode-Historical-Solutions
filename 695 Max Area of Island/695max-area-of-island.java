class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        int rows = grid.length;
        int cols = grid[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    int currentArea = dfs(grid, r, c, rows, cols);
                    maxArea = Math.max(maxArea, currentArea);
                }
            }
        }

        return maxArea;
    }

    private int dfs(int[][] grid, int r, int c, int rows, int cols) {
        // Out of bounds or water (0)
        if (r < 0 || r >= rows || c < 0 || c >= cols || grid[r][c] == 0) {
            return 0;
        }

        // Mark current land cell as visited by sinking it to 0
        grid[r][c] = 0;

        // Count current cell + explore all 4 directions
        int area = 1;
        area += dfs(grid, r - 1, c, rows, cols); // Up
        area += dfs(grid, r + 1, c, rows, cols); // Down
        area += dfs(grid, r, c - 1, rows, cols); // Left
        area += dfs(grid, r, c + 1, rows, cols); // Right

        return area;
    }
}