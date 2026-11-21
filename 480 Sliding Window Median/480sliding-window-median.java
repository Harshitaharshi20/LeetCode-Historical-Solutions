import java.util.*;

class Solution {
    private final PriorityQueue<Long> small = new PriorityQueue<>(Collections.reverseOrder());
    private final PriorityQueue<Long> large = new PriorityQueue<>();
    private final Map<Long, Integer> delayed = new HashMap<>();
    private int smallSize = 0;
    private int largeSize = 0;

    public double[] medianSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        double[] result = new double[n - k + 1];

        for (int i = 0; i < k; i++) {
            insert((long) nums[i]);
        }
        result[0] = getMedian(k);

        for (int i = k; i < n; i++) {
            insert((long) nums[i]);
            erase((long) nums[i - k]);
            result[i - k + 1] = getMedian(k);
        }

        return result;
    }

    private void insert(long num) {
        if (small.isEmpty() || num <= small.peek()) {
            small.offer(num);
            smallSize++;
        } else {
            large.offer(num);
            largeSize++;
        }
        rebalance();
    }

    private void erase(long num) {
        delayed.put(num, delayed.getOrDefault(num, 0) + 1);

        if (!small.isEmpty() && num <= small.peek()) {
            smallSize--;
            if (num == small.peek()) {
                prune(small);
            }
        } else {
            largeSize--;
            if (!large.isEmpty() && num == large.peek()) {
                prune(large);
            }
        }
        rebalance();
    }

    private void rebalance() {
        if (smallSize > largeSize + 1) {
            large.offer(small.poll());
            smallSize--;
            largeSize++;
            prune(small);
        } else if (smallSize < largeSize) {
            small.offer(large.poll());
            smallSize++;
            largeSize--;
            prune(large);
        }
    }

    private void prune(PriorityQueue<Long> heap) {
        while (!heap.isEmpty()) {
            long top = heap.peek();
            int count = delayed.getOrDefault(top, 0);
            if (count > 0) {
                if (count == 1) {
                    delayed.remove(top);
                } else {
                    delayed.put(top, count - 1);
                }
                heap.poll();
            } else {
                break;
            }
        }
    }

    private double getMedian(int k) {
        if ((k & 1) == 1) {
            return (double) small.peek();
        }
        return ((double) small.peek() + (double) large.peek()) / 2.0;
    }
}