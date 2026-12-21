class Solution {
    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int n = nums.length;
        int numWindows = n - k + 1;
        int[] w = new int[numWindows];

        // Sum of the first window of size k
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }
        w[0] = windowSum;

        // Slide window to compute sums for all starting indices
        for (int i = 1; i < numWindows; i++) {
            windowSum += nums[i + k - 1] - nums[i - 1];
            w[i] = windowSum;
        }

        // bestLeft[i]: best starting index in [0..i] for the first subarray
        int[] bestLeft = new int[numWindows];
        int bestIdx = 0;
        for (int i = 0; i < numWindows; i++) {
            if (w[i] > w[bestIdx]) {
                bestIdx = i;
            }
            bestLeft[i] = bestIdx;
        }

        // bestRight[i]: best starting index in [i..numWindows-1] for the third subarray
        int[] bestRight = new int[numWindows];
        bestIdx = numWindows - 1;
        for (int i = numWindows - 1; i >= 0; i--) {
            if (w[i] >= w[bestIdx]) {
                bestIdx = i;
            }
            bestRight[i] = bestIdx;
        }

        int[] ans = new int[3];
        int maxTotal = -1;

        // Middle subarray starts at `mid`, leaving [0..mid-k] and [mid+k..n-k]
        for (int mid = k; mid < numWindows - k; mid++) {
            int left = bestLeft[mid - k];
            int right = bestRight[mid + k];
            int total = w[left] + w[mid] + w[right];
            if (total > maxTotal) {
                maxTotal = total;
                ans[0] = left;
                ans[1] = mid;
                ans[2] = right;
            }
        }

        return ans;
    }
}