class Solution {
    public long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
        long left = -10_000_000_000L;
        long right = 10_000_000_000L;

        while (left < right) {
            long mid = left + (right - left) / 2;
            if (countPairsLessOrEqual(nums1, nums2, mid) >= k) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    private long countPairsLessOrEqual(int[] nums1, int[] nums2, long target) {
        long count = 0;
        int n2 = nums2.length;

        for (int x : nums1) {
            long lx = x;
            if (lx > 0) {
                // Count j where lx * nums2[j] <= target  <=>  nums2[j] <= floor(target / lx)
                int lo = 0, hi = n2;
                while (lo < hi) {
                    int midIdx = lo + (hi - lo) / 2;
                    if ((long) nums2[midIdx] * lx <= target) {
                        lo = midIdx + 1;
                    } else {
                        hi = midIdx;
                    }
                }
                count += lo;
            } else if (lx < 0) {
                // Count j where lx * nums2[j] <= target.
                // Since lx < 0, lx * nums2[j] decreases as j increases,
                // so valid j form a suffix [firstValid, n2 - 1].
                int lo = 0, hi = n2;
                while (lo < hi) {
                    int midIdx = lo + (hi - lo) / 2;
                    if ((long) nums2[midIdx] * lx <= target) {
                        hi = midIdx;
                    } else {
                        lo = midIdx + 1;
                    }
                }
                count += (n2 - lo);
            } else {
                // lx == 0: product is always 0
                if (target >= 0) {
                    count += n2;
                }
            }
        }

        return count;
    }
}