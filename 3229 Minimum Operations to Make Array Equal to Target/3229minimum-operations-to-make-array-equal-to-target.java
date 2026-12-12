class Solution {
    public long minimumOperations(int[] nums, int[] target) {
        long operations = Math.abs((long) target[0] - nums[0]);
        long prevDiff = (long) target[0] - nums[0];

        for (int i = 1; i < nums.length; i++) {
            long currDiff = (long) target[i] - nums[i];

            if ((currDiff > 0 && prevDiff > 0) || (currDiff < 0 && prevDiff < 0)) {
                long absCurr = Math.abs(currDiff);
                long absPrev = Math.abs(prevDiff);
                if (absCurr > absPrev) {
                    operations += absCurr - absPrev;
                }
            } else {
                operations += Math.abs(currDiff);
            }

            prevDiff = currDiff;
        }

        return operations;
    }
}