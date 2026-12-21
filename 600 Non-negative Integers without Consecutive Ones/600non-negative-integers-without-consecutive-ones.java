class Solution {
    public int findIntegers(int n) {
        // dp[i] = count of valid binary strings of length i without consecutive 1s
        int[] dp = new int[32];
        dp[0] = 1;
        dp[1] = 2;
        for (int i = 2; i < 32; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        int ans = 0;
        int prevBit = 0;

        // Scan bits from bit 30 down to bit 0
        for (int bit = 30; bit >= 0; bit--) {
            int currBit = (n >> bit) & 1;

            if (currBit == 1) {
                // Setting this bit to 0 allows any valid suffix of length `bit`
                ans += dp[bit];

                // If previous bit was also 1, placing 1 here creates consecutive ones;
                // no remaining numbers >= current prefix can be valid.
                if (prevBit == 1) {
                    return ans;
                }
            }

            prevBit = currBit;
        }

        // n itself has no consecutive ones, so include n
        return ans + 1;
    }
}