class Solution {
    public int uniquePaths(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int MOD = 1_000_000_007;

        int[][][] memo = new int[m][n][2];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                memo[i][j][0] = -2;
                memo[i][j][1] = -2;
            }
        }

        long[][] dp = new long[m][n];
        dp[0][0] = 1;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (dp[i][j] == 0) continue;

                for (int dir = 0; dir < 2; dir++) {
                    int[] target = getJump(i, j, dir, grid, memo);
                    int tr = target[0];
                    int tc = target[1];
                    if (tr != -1 && tc != -1) {
                        dp[tr][tc] = (dp[tr][tc] + dp[i][j]) % MOD;
                    }
                }
            }
        }

        return (int) dp[m - 1][n - 1];
    }

    private int[] getJump(int r, int c, int dir, int[][] grid, int[][][] memo) {
        if (memo[r][c][dir] != -2) {
            int val = memo[r][c][dir];
            if (val == -1) return new int[]{-1, -1};
            return new int[]{val / grid[0].length, val % grid[0].length};
        }

        int m = grid.length;
        int n = grid[0].length;

        int nr = r + (dir == 1 ? 1 : 0);
        int nc = c + (dir == 0 ? 1 : 0);

        int[] res;
        if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
            res = new int[]{-1, -1};
        } else if (grid[nr][nc] == 0) {
            res = new int[]{nr, nc};
        } else {
            int nextDir = 1 - dir;
            res = getJump(nr, nc, nextDir, grid, memo);
        }

        if (res[0] == -1) {
            memo[r][c][dir] = -1;
        } else {
            memo[r][c][dir] = res[0] * n + res[1];
        }
        return res;
    }
}