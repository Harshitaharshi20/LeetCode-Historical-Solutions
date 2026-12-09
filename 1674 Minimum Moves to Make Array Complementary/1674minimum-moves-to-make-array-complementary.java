class Solution {
    public int minMoves(int[] nums, int limit) {
        int n = nums.length;
        int[] delta = new int[2 * limit + 2];

        for (int i = 0; i < n / 2; i++) {
            int a = nums[i];
            int b = nums[n - 1 - i];

            delta[2] += 2;
            delta[2 * limit + 1] -= 2;

            int low = Math.min(a, b) + 1;
            int high = Math.max(a, b) + limit;
            delta[low] -= 1;
            delta[high + 1] += 1;

            // 0 moves needed when target sum equals a + b
            int sum = a + b;
            delta[sum] -= 1;
            delta[sum + 1] += 1;
        }

        int ans = n; // At most n moves (1 move per element)
        int currentMoves = 0;
        for (int x = 2; x <= 2 * limit; x++) {
            currentMoves += delta[x];
            ans = Math.min(ans, currentMoves);
        }

        return ans;
    }
}