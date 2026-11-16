class Solution {
    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    
    public int longestIncreasingPath(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }
        
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] memo = new int[m][n];
        int maxLen = 0;
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                maxLen = Math.max(maxLen, dfs(matrix, i, j, m, n, memo));
            }
        }
        
        return maxLen;
    }
    
    private int dfs(int[][] matrix, int r, int c, int m, int n, int[][] memo) {
        if (memo[r][c] != 0) {
            return memo[r][c];
        }
        
        int maxPath = 1;
        
        for (int[] dir : DIRS) {
            int nextR = r + dir[0];
            int nextC = c + dir[1];
            
            if (nextR >= 0 && nextR < m && nextC >= 0 && nextC < n && matrix[nextR][nextC] > matrix[r][c]) {
                maxPath = Math.max(maxPath, 1 + dfs(matrix, nextR, nextC, m, n, memo));
            }
        }
        
        // Memoize and return
        memo[r][c] = maxPath;
        return maxPath;
    }
}