class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Normal pyramids: apex at (r, c) expands downward to row r + 1
        int[][] dp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    dp[r][c] = 0;
                } else if (r == m - 1) {
                    dp[r][c] = 1;
                } else {
                    int downLeft = (c > 0) ? dp[r + 1][c - 1] : 0;
                    int downMid = dp[r + 1][c];
                    int downRight = (c + 1 < n) ? dp[r + 1][c + 1] : 0;
                    dp[r][c] = 1 + Math.min(downMid, Math.min(downLeft, downRight));
                    total += dp[r][c] - 1;
                }
            }
        }

        // 2. Inverse pyramids: apex at (r, c) expands upward to row r - 1
        int[][] inv = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    inv[r][c] = 0;
                } else if (r == 0) {
                    inv[r][c] = 1;
                } else {
                    int upLeft = (c > 0) ? inv[r - 1][c - 1] : 0;
                    int upMid = inv[r - 1][c];
                    int upRight = (c + 1 < n) ? inv[r - 1][c + 1] : 0;
                    inv[r][c] = 1 + Math.min(upMid, Math.min(upLeft, upRight));
                    total += inv[r][c] - 1;
                }
            }
        }

        return total;
    }
}