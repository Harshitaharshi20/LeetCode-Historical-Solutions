import java.util.concurrent.ThreadLocalRandom;

class Solution {
    private final long[] prefixSums;
    private final long totalSum;

    public Solution(int[] w) {
        prefixSums = new long[w.length];
        long runningSum = 0;
        for (int i = 0; i < w.length; i++) {
            runningSum += w[i];
            prefixSums[i] = runningSum;
        }
        totalSum = runningSum;
    }

    public int pickIndex() {
        // Pick a random integer in [1, totalSum]
        long target = ThreadLocalRandom.current().nextLong(1, totalSum + 1);

        int left = 0;
        int right = prefixSums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (prefixSums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }
}