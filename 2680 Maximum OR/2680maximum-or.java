class Solution {
    public long maximumOr(int[] nums, int k) {
        int n = nums.length;
        long[] prefix = new long[n];
        long[] suffix = new long[n];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] | nums[i - 1];
        }

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] | nums[i + 1];
        }

        long maxOr = 0;
        for (int i = 0; i < n; i++) {
            long shifted = (long) nums[i] << k;
            long currentOr = prefix[i] | shifted | suffix[i];
            if (currentOr > maxOr) {
                maxOr = currentOr;
            }
        }

        return maxOr;
    }
}