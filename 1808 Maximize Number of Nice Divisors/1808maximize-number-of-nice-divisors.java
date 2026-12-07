class Solution {
    private static final long MOD = 1_000_000_007L;

    public int maxNiceDivisors(int primeFactors) {
        if (primeFactors <= 3) {
            return primeFactors;
        }

        int quotient = primeFactors / 3;
        int remainder = primeFactors % 3;

        if (remainder == 0) {
            return (int) modPow(3L, quotient, MOD);
        } else if (remainder == 1) {
            long result = (modPow(3L, quotient - 1, MOD) * 4L) % MOD;
            return (int) result;
        } else { // remainder == 2
            long result = (modPow(3L, quotient, MOD) * 2L) % MOD;
            return (int) result;
        }
    }

    private long modPow(long base, long exp, long mod) {
        long res = 1L;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                res = (res * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }
}