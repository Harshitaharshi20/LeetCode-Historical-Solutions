import java.util.Arrays;

class Solution {
    public int maxDifference(String s, int k) {
        int n = s.length();
        int ans = Integer.MIN_VALUE;

        for (char a = '0'; a <= '4'; a++) {
            for (char b = '0'; b <= '4'; b++) {
                if (a == b) continue;

                int[] prefA = new int[n + 1];
                int[] prefB = new int[n + 1];

                for (int i = 0; i < n; i++) {
                    char ch = s.charAt(i);
                    prefA[i + 1] = prefA[i] + (ch == a ? 1 : 0);
                    prefB[i + 1] = prefB[i] + (ch == b ? 1 : 0);
                }

                // bestMin[pa][pb] = min(prefA[idx] - prefB[idx]) for valid prefix indices idx
                int[][] bestMin = new int[2][2];
                for (int[] row : bestMin) {
                    Arrays.fill(row, Integer.MAX_VALUE / 4);
                }

                // left tracks candidate start-prefix indices (so substring starts at left)
                int left = 0;
                for (int right = k; right <= n; right++) {
                    // Ensure window [left, right) has length >= k and b appears >= 2 times
                    // while keeping bestMin valid for current/future right endpoints
                    while (right - left >= k && prefB[right] - prefB[left] >= 2) {
                        int pa = prefA[left] & 1;
                        int pb = prefB[left] & 1;
                        int diff = prefA[left] - prefB[left];
                        if (diff < bestMin[pa][pb]) {
                            bestMin[pa][pb] = diff;
                        }
                        left++;
                    }

                    // If prefB[right] - prefB[left - 1] was >= 2, we can use prefixes up to left - 1
                    // Wait: if left > 0 and prefB[right] - prefB[left - 1] >= 2, left-1 was already added.
                    // What if prefB[right] - prefB[left] < 2, could an earlier index still have freq[b] >= 2?
                    // No, because prefB is non-decreasing, so smaller indices have >= prefB[right] - prefB[idx].
                    int reqPa = (prefA[right] & 1) ^ 1;
                    int reqPb = prefB[right] & 1;

                    if (bestMin[reqPa][reqPb] < Integer.MAX_VALUE / 8) {
                        int candidate = (prefA[right] - prefB[right]) - bestMin[reqPa][reqPb];
                        if (candidate > ans) {
                            ans = candidate;
                        }
                    }
                }
            }
        }

        return ans;
    }
}