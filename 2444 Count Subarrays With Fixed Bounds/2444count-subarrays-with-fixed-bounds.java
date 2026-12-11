class Solution {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        long count = 0;
        int badIdx = -1;
        int minIdx = -1;
        int maxIdx = -1;

        for (int i = 0; i < nums.length; i++) {
            int val = nums[i];

            if (val < minK || val > maxK) {
                badIdx = i;
            }
            if (val == minK) {
                minIdx = i;
            }
            if (val == maxK) {
                maxIdx = i;
            }

            int validStart = Math.min(minIdx, maxIdx);
            if (validStart > badIdx) {
                count += (validStart - badIdx);
            }
        }

        return count;
    }
}