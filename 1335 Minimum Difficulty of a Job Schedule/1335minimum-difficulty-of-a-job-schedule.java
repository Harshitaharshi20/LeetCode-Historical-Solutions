import java.util.Arrays;

class Solution {
    private Integer[][] memo;
    private int[] jobDifficulty;
    private int n;

    public int minDifficulty(int[] jobDifficulty, int d) {
        this.jobDifficulty = jobDifficulty;
        this.n = jobDifficulty.length;
        
        if (n < d) return -1;
        
        memo = new Integer[n][d + 1];
        
        return dfs(0, d);
    }
    
    private int dfs(int i, int daysLeft) {
        if (daysLeft == 0 && i == n) return 0;
        if (daysLeft == 0 || i == n) return 1000000; 
        if (memo[i][daysLeft] != null) {
            return memo[i][daysLeft];
        }
        
        int maxDifficulty = 0;
        int minTotalDifficulty = 1000000;
        
        for (int j = i; j <= n - daysLeft; j++) {
            maxDifficulty = Math.max(maxDifficulty, jobDifficulty[j]);
            int remainingDifficulty = dfs(j + 1, daysLeft - 1);
            minTotalDifficulty = Math.min(minTotalDifficulty, maxDifficulty + remainingDifficulty);
        }
        
        return memo[i][daysLeft] = minTotalDifficulty;
    }
}