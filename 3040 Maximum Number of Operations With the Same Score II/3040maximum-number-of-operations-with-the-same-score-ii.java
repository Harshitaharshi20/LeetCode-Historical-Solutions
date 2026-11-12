import java.util.Arrays;

class Solution {
    private Integer[][] memo;

    public int maxOperations(int[] nums) {
        int n = nums.length;
        int maxOps = 0;

        // Try all 3 possible scores from the first operation
        // 1. Delete first two elements
        memo = new Integer[n][n];
        maxOps = Math.max(maxOps, 1 + solve(nums, 2, n - 1, nums[0] + nums[1]));

        // 2. Delete last two elements
        memo = new Integer[n][n];
        maxOps = Math.max(maxOps, 1 + solve(nums, 0, n - 3, nums[n - 2] + nums[n - 1]));

        // 3. Delete first and last elements
        memo = new Integer[n][n];
        maxOps = Math.max(maxOps, 1 + solve(nums, 1, n - 2, nums[0] + nums[n - 1]));

        return maxOps;
    }

    private int solve(int[] nums, int l, int r, int targetScore) {
        if (l >= r) {
            return 0;
        }

        if (memo[l][r] != null) {
            return memo[l][r];
        }

        int res = 0;

        // Option 1: Delete first two elements
        if (l + 1 <= r && nums[l] + nums[l + 1] == targetScore) {
            res = Math.max(res, 1 + solve(nums, l + 2, r, targetScore));
        }

        // Option 2: Delete last two elements
        if (r - 1 >= l && nums[r - 1] + nums[r] == targetScore) {
            res = Math.max(res, 1 + solve(nums, l, r - 2, targetScore));
        }

        // Option 3: Delete first and last elements
        if (l <= r && nums[l] + nums[r] == targetScore) {
            res = Math.max(res, 1 + solve(nums, l + 1, r - 1, targetScore));
        }

        return memo[l][r] = res;
    }
}