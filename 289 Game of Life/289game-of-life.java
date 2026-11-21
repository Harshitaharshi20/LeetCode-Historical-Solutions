class Solution {
    private static final int[][] DIRS = {
        {-1, -1}, {-1, 0}, {-1, 1},
        { 0, -1},          { 0, 1},
        { 1, -1}, { 1, 0}, { 1, 1}
    };

    public void gameOfLife(int[][] board) {
        int m = board.length;
        int n = board[0].length;

        // Pass 1: Encode transitions using states 2 and 3
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int liveNeighbors = countLiveNeighbors(board, r, c, m, n);
                boolean isCurrentlyLive = (board[r][c] == 1 || board[r][c] == 3);

                if (isCurrentlyLive) {
                    // Rules 1 & 3: dies if < 2 or > 3 live neighbors; Rule 2: survives if 2 or 3
                    if (liveNeighbors == 2 || liveNeighbors == 3) {
                        board[r][c] = 3; // Live -> Live
                    } else {
                        board[r][c] = 1; // Live -> Dead
                    }
                } else {
                    // Rule 4: dead cell becomes live with exactly 3 live neighbors
                    if (liveNeighbors == 3) {
                        board[r][c] = 2; // Dead -> Live
                    }
                }
            }
        }

        // Pass 2: Normalize to final 0s and 1s
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                board[r][c] = (board[r][c] >= 2) ? 1 : 0;
            }
        }
    }

    private int countLiveNeighbors(int[][] board, int r, int c, int m, int n) {
        int count = 0;
        for (int[] d : DIRS) {
            int nr = r + d[0];
            int nc = c + d[1];
            if (nr >= 0 && nr < m && nc >= 0 && nc < n) {
                if (board[nr][nc] == 1 || board[nr][nc] == 3) {
                    count++;
                }
            }
        }
        return count;
    }
}