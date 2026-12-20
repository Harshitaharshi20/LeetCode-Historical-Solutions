import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMax = 0;
        long sumMin = 0;

        // Monotonic decreasing stack for subarray maximums
        Deque<Integer> maxStack = new ArrayDeque<>();
        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MAX_VALUE : nums[i];
            while (!maxStack.isEmpty() && nums[maxStack.peek()] <= curr) {
                int mid = maxStack.pop();
                int left = maxStack.isEmpty() ? -1 : maxStack.peek();
                long count = (long) (mid - left) * (i - mid);
                sumMax += count * nums[mid];
            }
            maxStack.push(i);
        }

        // Monotonic increasing stack for subarray minimums
        Deque<Integer> minStack = new ArrayDeque<>();
        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MIN_VALUE : nums[i];
            while (!minStack.isEmpty() && nums[minStack.peek()] >= curr) {
                int mid = minStack.pop();
                int left = minStack.isEmpty() ? -1 : minStack.peek();
                long count = (long) (mid - left) * (i - mid);
                sumMin += count * nums[mid];
            }
            minStack.push(i);
        }

        return sumMax - sumMin;
    }
}