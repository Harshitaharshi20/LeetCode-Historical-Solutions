class Solution {
    public int countPalindromes(String s) {
        int n = s.length();
        long mod = 1_000_000_007;
        
        // prefixCount[d1][d2] stores the count of subsequence "d1d2" seen so far from the left
        long[][] prefixCount = new long[10][10];
        // suffixCount[d1][d2] stores the count of subsequence "d1d2" seen from the right
        long[][] suffixCount = new long[10][10];
        
        // Precompute all suffix counts from right to left
        long[] singleSuffix = new long[10];
        for (int i = n - 1; i >= 0; i--) {
            int d = s.charAt(i) - '0';
            for (int j = 0; j < 10; j++) {
                suffixCount[d][j] = (suffixCount[d][j] + singleSuffix[j]) % mod;
            }
            singleSuffix[d]++;
        }
        
        long totalCount = 0;
        long[] singlePrefix = new long[10];
        
        // Iterate through each character as the middle element of the palindrome
        for (int i = 0; i < n; i++) {
            int midDigit = s.charAt(i) - '0';
            
            // Remove current element from suffix counts since it's now the middle element
            singleSuffix[midDigit]--;
            for (int j = 0; j < 10; j++) {
                suffixCount[midDigit][j] = (suffixCount[midDigit][j] - singleSuffix[j] + mod) % mod;
            }
            
            // Check all pairs (d1, d2) for prefix "d1d2" and suffix "d2d1"
            for (int d1 = 0; d1 < 10; d1++) {
                for (int d2 = 0; d2 < 10; d2++) {
                    long leftWays = prefixCount[d1][d2];
                    long rightWays = suffixCount[d2][d1];
                    totalCount = (totalCount + leftWays * rightWays) % mod;
                }
            }
            
            // Update prefix counts by adding current element
            for (int j = 0; j < 10; j++) {
                prefixCount[j][midDigit] = (prefixCount[j][midDigit] + singlePrefix[j]) % mod;
            }
            singlePrefix[midDigit]++;
        }
        
        return (int) totalCount;
    }
}