class Solution {
    private int paths = 0;
    private int rows;
    private int cols;
    private final int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int uniquePathsIII(int[][] grid) {
        rows = grid.length;
        cols = grid[0].length;

        int startR = 0;
        int startC = 0;
        int emptyCount = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    startR = r;
                    startC = c;
                } else if (grid[r][c] == 0) {
                    emptyCount++;
                }
            }
        }

        // We need to walk over every '0' square and then step onto '2'
        dfs(grid, startR, startC, emptyCount + 1);
        return paths;
    }

    private void dfs(int[][] grid, int r, int c, int remain) {
        if (r < 0 || r >= rows || c < 0 || c >= cols || grid[r][c] == -1) {
            return;
        }

        if (grid[r][c] == 2) {
            if (remain == 0) {
                paths++;
            }
            return;
        }

        int original = grid[r][c];
        grid[r][c] = -1; // Mark visited for the current path

        for (int[] d : dirs) {
            dfs(grid, r + d[0], c + d[1], remain - 1);
        }

        grid[r][c] = original; // Backtrack
    }
}