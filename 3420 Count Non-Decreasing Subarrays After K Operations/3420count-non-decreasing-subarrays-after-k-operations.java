import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        long totalSubarrays = 0;
        long currentCost = 0;
        
        // Monotonic decreasing deque storing indices of "peaks" in the current window [l, r]
        Deque<Integer> dq = new ArrayDeque<>();
        int r = n - 1;

        for (int l = n - 1; l >= 0; l--) {
            // 1. Add nums[l] to the left of the window:
            // Any elements in the deque smaller than nums[l] must be raised to match nums[l].
            while (!dq.isEmpty() && nums[dq.peekFirst()] < nums[l]) {
                int idx = dq.pollFirst();
                int nextIdx = dq.isEmpty() ? r + 1 : dq.peekFirst();
                currentCost += (long) (nextIdx - idx) * (nums[l] - nums[idx]);
            }
            dq.addFirst(l);

            // 2. Shrink the window from the right if total operations exceed k
            while (currentCost > k) {
                // The rightmost peak (dq.peekLast()) dictates the target height at index r
                int rightmostPeak = dq.peekLast();
                currentCost -= (nums[rightmostPeak] - nums[r]);
                
                // If r itself was that peak, remove it from the deque
                if (rightmostPeak == r) {
                    dq.pollLast();
                }
                r--;
            }

            // All subarrays starting at l and ending anywhere from l to r are valid
            totalSubarrays += (r - l + 1);
        }

        return totalSubarrays;
    }
}