class Solution {
    private static final int MOD = 1_000_000_007;

    public int numberOfSequence(int n, int[] sick) {
        int m = sick.length;
        int totalUninfected = n - m;
        if (totalUninfected <= 0) {
            return 1;
        }

        long[] fact = new long[totalUninfected + 1];
        long[] invFact = new long[totalUninfected + 1];
        fact[0] = 1;
        for (int i = 1; i <= totalUninfected; i++) {
            fact[i] = (fact[i - 1] * i) % MOD;
        }
        invFact[totalUninfected] = modPow(fact[totalUninfected], MOD - 2);
        for (int i = totalUninfected; i >= 1; i--) {
            invFact[i - 1] = (invFact[i] * i) % MOD;
        }

        // Start with totalUninfected! and divide out each segment's factorial
        long ways = fact[totalUninfected];
        int interiorTwoPower = 0;

        // Leading boundary segment: indices [0, sick[0] - 1]
        int leftLen = sick[0];
        if (leftLen > 0) {
            ways = (ways * invFact[leftLen]) % MOD;
        }

        // Interior segments between consecutive sick indices: (sick[i - 1], sick[i])
        for (int i = 1; i < m; i++) {
            int segLen = sick[i] - sick[i - 1] - 1;
            if (segLen > 0) {
                ways = (ways * invFact[segLen]) % MOD;
                interiorTwoPower += segLen - 1;
            }
        }

        // Trailing boundary segment: indices [sick[m - 1] + 1, n - 1]
        int rightLen = (n - 1) - sick[m - 1];
        if (rightLen > 0) {
            ways = (ways * invFact[rightLen]) % MOD;
        }

        ways = (ways * modPow(2, interiorTwoPower)) % MOD;
        return (int) ways;
    }

    private long modPow(long base, long exp) {
        long result = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result = (result * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return result;
    }
}