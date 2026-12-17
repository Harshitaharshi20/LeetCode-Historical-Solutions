class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // left[i]: length of longest arithmetic subarray ending at i
        // right[i]: length of longest arithmetic subarray starting at i
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        // Baseline: best arithmetic subarray with 0 replacements (or extending by 1 at an end)
        int ans = 2;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);
            // Change nums[0] to extend right[1] by 1 on the left
            if (i == 0 && n > 1) {
                ans = Math.max(ans, right[1] + 1);
            }
            // Change nums[n - 1] to extend left[n - 2] by 1 on the right
            if (i == n - 1 && n > 1) {
                ans = Math.max(ans, left[n - 2] + 1);
            }
        }

        // Try replacing each interior index i with an integer that bridges left[i - 1] and right[i + 1]
        for (int i = 1; i < n - 1; i++) {
            // Option A: extend left subarray ending at i - 1 by 1 (change nums[i])
            ans = Math.max(ans, left[i - 1] + 1);

            // Option B: extend right subarray starting at i + 1 by 1 (change nums[i])
            ans = Math.max(ans, right[i + 1] + 1);

            // Option C: connect left[i - 1] and right[i + 1] if nums[i + 1] - nums[i - 1] is even
            long diff = (long) nums[i + 1] - nums[i - 1];
            if (diff % 2 == 0) {
                long d = diff / 2;
                boolean leftMatches = (i - 1 == 0) || ((long) nums[i - 1] - nums[i - 2] == d);
                boolean rightMatches = (i + 1 == n - 1) || ((long) nums[i + 2] - nums[i + 1] == d);

                if (leftMatches && rightMatches) {
                    // Replace nums[i] with nums[i - 1] + d; both sides follow step d
                    ans = Math.max(ans, left[i - 1] + right[i + 1] + 1);
                } else if (leftMatches) {
                    // Only left side matches step d; nums[i] extends left[i - 1], and right[i + 1] has length at least 2
                    ans = Math.max(ans, left[i - 1] + 2);
                } else if (rightMatches) {
                    // Only right side matches step d; nums[i] extends right[i + 1], and left[i - 1] has length at least 2
                    ans = Math.max(ans, right[i + 1] + 2);
                }
            }
        }

        return ans;
    }
}