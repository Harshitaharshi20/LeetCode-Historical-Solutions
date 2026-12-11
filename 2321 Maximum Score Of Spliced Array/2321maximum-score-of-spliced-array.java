class Solution {
    public int maximumsSplicedArray(int[] nums1, int[] nums2) {
        int n = nums1.length;
        long sum1 = 0, sum2 = 0;

        for (int i = 0; i < n; i++) {
            sum1 += nums1[i];
            sum2 += nums2[i];
        }

        // Max gain if we splice elements from nums2 into nums1
        long gainForNums1 = maxSubarrayGain(nums1, nums2);
        // Max gain if we splice elements from nums1 into nums2
        long gainForNums2 = maxSubarrayGain(nums2, nums1);

        long bestScore = Math.max(sum1 + gainForNums1, sum2 + gainForNums2);
        return (int) bestScore;
    }

    private long maxSubarrayGain(int[] base, int[] donor) {
        long currentGain = 0;
        long maxGain = 0; // 0 represents choosing not to swap (empty/non-positive gain)

        for (int i = 0; i < base.length; i++) {
            long diff = (long) donor[i] - base[i];
            currentGain = Math.max(diff, currentGain + diff);
            maxGain = Math.max(maxGain, currentGain);
        }

        return maxGain;
    }
}