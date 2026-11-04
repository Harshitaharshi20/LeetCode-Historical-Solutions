
import java.util.*;

class Solution {

    class Fenwick {
        int n;
        long[] count, sum;

        Fenwick(int n) {
            this.n = n;
            count = new long[n + 1];
            sum = new long[n + 1];
        }

        void update(int i, int c, long s) {
            for (; i <= n; i += i & -i) {
                count[i] += c;
                sum[i] += s;
            }
        }

        long queryCount(int i) {
            long res = 0;
            for (; i > 0; i -= i & -i)
                res += count[i];
            return res;
        }

        long querySum(int i) {
            long res = 0;
            for (; i > 0; i -= i & -i)
                res += sum[i];
            return res;
        }

        int kth(long k) {
            int idx = 0;

            for (int bit = Integer.highestOneBit(n);
                 bit > 0; bit >>= 1) {

                int next = idx + bit;

                if (next <= n && count[next] < k) {
                    idx = next;
                    k -= count[next];
                }
            }

            return idx + 1;
        }
    }

    public long minOperations(int[] nums, int x, int k) {

        int n = nums.length;

        if ((long) x * k > n)
            return -1;

        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int m = 0;
        for (int v : sorted) {
            if (m == 0 || sorted[m - 1] != v) {
                sorted[m++] = v;
            }
        }

        int[] arr = Arrays.copyOf(sorted, m);

        int[] id = new int[n];

        for (int i = 0; i < n; i++) {
            id[i] = Arrays.binarySearch(arr, nums[i]) + 1;
        }

        Fenwick bit = new Fenwick(m);

        long[] cost = new long[n - x + 1];

        for (int i = 0; i < x; i++) {
            bit.update(id[i], 1, nums[i]);
        }

        for (int i = 0; i <= n - x; i++) {

            // Find median
            long medianRank = (x + 1L) / 2;
            int pos = bit.kth(medianRank);
            long median = arr[pos - 1];

            // Values on left and right of median
            long leftCount = bit.queryCount(pos);
            long leftSum = bit.querySum(pos);

            long totalSum = bit.querySum(m);
            long rightCount = x - leftCount;
            long rightSum = totalSum - leftSum;

            // Minimum operations to equalize this window
            cost[i] =
                median * leftCount - leftSum
                + rightSum - median * rightCount;

            // Slide window
            if (i < n - x) {
                bit.update(id[i], -1, -((long) nums[i]));
                bit.update(id[i + x], 1, nums[i + x]);
            }
        }

        // Dynamic Programming
        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        for (int j = 1; j <= k; j++) {

            Arrays.fill(curr, INF);

            for (int i = 1; i <= n; i++) {

                // Do not select a subarray ending here
                curr[i] = curr[i - 1];

                // Select a subarray of size x
                if (i >= x && prev[i - x] != INF) {

                    curr[i] = Math.min(
                        curr[i],
                        prev[i - x] + cost[i - x]
                    );
                }
            }

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return prev[n];
    }
}
