import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;

        long min1 = nums[0];
        long min2 = nums[1];
        long max2 = nums[n - 2];
        long max1 = nums[n - 1];
        long bound = 100_000L;

        long case1 = min1 * min2 * bound;   // two smallest * 10^5
        long case2 = max2 * max1 * bound;   // two largest * 10^5
        long case3 = min1 * max1 * (-bound); // smallest * largest * (-10^5)

        return Math.max(case1, Math.max(case2, case3));
    }
}