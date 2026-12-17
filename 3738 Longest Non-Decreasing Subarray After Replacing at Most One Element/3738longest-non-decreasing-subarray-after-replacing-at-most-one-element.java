class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // pref[i]: length of longest non-decreasing subarray ending at index i
        int[] pref = new int[n];
        pref[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 1;
            }
            ans = Math.max(ans, pref[i]);
        }

        // suff[i]: length of longest non-decreasing subarray starting at index i
        int[] suff = new int[n];
        suff[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            } else {
                suff[i] = 1;
            }
            ans = Math.max(ans, suff[i]);
        }

        // Option 1: Replace an element at index i to bridge left and right runs
        for (int i = 0; i < n; i++) {
            int leftLen = (i > 0) ? pref[i - 1] : 0;
            int rightLen = (i + 1 < n) ? suff[i + 1] : 0;

            // Can we pick a valid value for nums[i] so left run + nums[i] + right run is non-decreasing?
            // If i == 0 or i == n - 1, there's no two-sided constraint, so we can always bridge.
            // In general, a value x exists with prev <= x <= next iff prev <= next (or one side is absent).
            boolean canBridge = true;
            if (i > 0 && i + 1 < n) {
                canBridge = (nums[i - 1] <= nums[i + 1]);
            }

            if (canBridge) {
                ans = Math.max(ans, leftLen + 1 + rightLen);
            } else {
                // Even if we can't bridge both sides cleanly with a single value,
                // replacing nums[i] can still extend one side by 1
                ans = Math.max(ans, Math.max(leftLen + 1, rightLen + 1));
            }
        }

        return ans;
    }
}
