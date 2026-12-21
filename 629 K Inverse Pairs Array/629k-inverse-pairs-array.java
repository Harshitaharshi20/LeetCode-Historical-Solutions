class Solution {
    private static final int MOD = 1_000_000_007;

    public int kInversePairs(int n, int k) {
        // dp[i][j] = number of permutations of [1..i] with j inverse pairs
        long[][] dp = new long[n + 1][k + 1];
        dp[0][0] = 1;

        for (int i = 1; i <= n; i++) {
            // prefixSum tracks sum of dp[i - 1][x] over a sliding window of length at most i
            long prefixSum = 0;
            for (int j = 0; j <= k; j++) {
                prefixSum = (prefixSum + dp[i - 1][j]) % MOD;

                // Placing i at the end can add at most (i - 1) new inverse pairs,
                // so exclude dp[i - 1][j - i] when j >= i.
                if (j >= i) {
                    prefixSum = (prefixSum - dp[i - 1][j - i] + MOD) % MOD;
                }

                dp[i][j] = prefixSum;
            }
        }

        return (int) dp[n][k];
    }
}