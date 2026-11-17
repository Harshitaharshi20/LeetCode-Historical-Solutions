class Solution {
    private static List<Integer>[] divisors = new ArrayList[201];
    
    static {
        for (int i = 1; i <= 200; i++) {
            divisors[i] = new ArrayList<>();
            for (int d = 1; d < i; d++) {
                if (i % d == 0) {
                    divisors[i].add(d);
                }
            }
        }
    }

    public int minimumChanges(String s, int k) {
        int n = s.length();
        char[] chars = s.toCharArray();
        
            int[][] cost = new int[n][n];
        
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                int minChanges = Integer.MAX_VALUE;
                
                // Try all valid divisors d of the current substring length
                for (int d : divisors[len]) {
                    int currentChanges = 0;
                    // Check each of the d groups
                    for (int startOffset = 0; startOffset < d; startOffset++) {
                        int left = i + startOffset;
                        int right = j - (d - 1 - startOffset); // Corresponding end position in the group
                        
                        while (left < right) {
                            if (chars[left] != chars[right]) {
                                currentChanges++;
                            }
                            left += d;
                            right -= d;
                        }
                    }
                    minChanges = Math.min(minChanges, currentChanges);
                }
                cost[i][j] = minChanges;
            }
        }
        
        int[][] dp = new int[n + 1][k + 1];
        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], 1000000);
        }
        dp[0][0] = 0;
        
        for (int parts = 1; parts <= k; parts++) {
            for (int i = 0; i < n; i++) {
              
                for (int j = i + 1; j < n; j++) {
                    if (j - i + 1 >= 2) {
                        dp[j + 1][parts] = Math.min(dp[j + 1][parts], dp[i][parts - 1] + cost[i][j]);
                    }
                }
            }
        }
        
        return dp[n][k];
    }
}
