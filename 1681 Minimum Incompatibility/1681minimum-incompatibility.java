import java.util.Arrays;

class Solution {
    public int minimumIncompatibility(int[] nums, int k) {
        int n = nums.length;
        int m = n / k;
        if (m == 1) {
            return 0;
        }
        int[] freq = new int[n + 1];
        for (int x : nums) {
            if (++freq[x] > k) {
                return -1;
            }
        }

        Arrays.sort(nums);
        int totalMasks = 1 << n;
        int[] maskCost = new int[totalMasks];
        Arrays.fill(maskCost, -1);
        
        for (int mask = 0; mask < totalMasks; mask++) {
            if (Integer.bitCount(mask) != m) {
                continue;
            }

            int minVal = Integer.MAX_VALUE;
            int maxVal = Integer.MIN_VALUE;
            int prevVal = -1;
            boolean valid = true;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    int val = nums[i];
                    if (val == prevVal) {
                        valid = false;
                        break;
                    }
                    prevVal = val;
                    if (val < minVal) minVal = val;
                    if (val > maxVal) maxVal = val;
                }
            }

            if (valid) {
                maskCost[mask] = maxVal - minVal;
            }
        }

        final int INF = Integer.MAX_VALUE / 4;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, INF);
        dp[0] = 0;

        // Transition across masks whose size is a multiple of m
        for (int mask = 1; mask < totalMasks; mask++) {
            int bits = Integer.bitCount(mask);
            if (bits % m != 0) {
                continue;
            }

            for (int sub = mask; sub > 0; sub = (sub - 1) & mask) {
                if (Integer.bitCount(sub) == m && maskCost[sub] != -1) {
                    int prevMask = mask ^ sub;
                    if (dp[prevMask] != INF) {
                        dp[mask] = Math.min(dp[mask], dp[prevMask] + maskCost[sub]);
                    }
                }
            }
        }

        return dp[totalMasks - 1] == INF ? -1 : dp[totalMasks - 1];
    }
}