class Solution {
    public int maximumGap(int[] nums) {
        if (nums == null || nums.length < 2) {
            return 0;
        }

        int n = nums.length;
        
        // Find the minimum and maximum values in the array
        int minVal = nums[0];
        int maxVal = nums[0];
        for (int num : nums) {
            minVal = Math.min(minVal, num);
            maxVal = Math.max(maxVal, num);
        }

        // If all elements are the same, the max gap is 0
        if (minVal == maxVal) {
            return 0;
        }

        // Calculate the minimum possible gap (bucket size)
        int bucketSize = Math.max(1, (maxVal - minVal) / (n - 1));
        // Number of buckets
        int bucketCount = (maxVal - minVal) / bucketSize + 1;

        // Each bucket will store the minimum and maximum values falling into it
        int[] bucketMin = new int[bucketCount];
        int[] bucketMax = new int[bucketCount];
        boolean[] bucketHasValue = new boolean[bucketCount];

        for (int i = 0; i < bucketCount; i++) {
            bucketMin[i] = Integer.MAX_VALUE;
            bucketMax[i] = Integer.MIN_VALUE;
        }

        // Distribute numbers into buckets
        for (int num : nums) {
            int bucketIdx = (num - minVal) / bucketSize;
            bucketMin[bucketIdx] = Math.min(bucketMin[bucketIdx], num);
            bucketMax[bucketIdx] = Math.max(bucketMax[bucketIdx], num);
            bucketHasValue[bucketIdx] = true;
        }

        // Scan buckets to find the maximum gap
        int maxGap = 0;
        int previousMax = minVal;

        for (int i = 0; i < bucketCount; i++) {
            if (!bucketHasValue[i]) {
                continue;
            }
            maxGap = Math.max(maxGap, bucketMin[i] - previousMax);
            previousMax = bucketMax[i];
        }

        return maxGap;
    }
}