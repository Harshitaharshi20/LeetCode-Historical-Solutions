import java.util.PriorityQueue;

class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;

        PriorityQueue<int[]> minCapitalHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        PriorityQueue<Integer> maxProfitHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(b, a)
        );

        for (int i = 0; i < n; i++) {
            minCapitalHeap.offer(new int[]{capital[i], profits[i]});
        }

        long currentCapital = w;

        for (int i = 0; i < k; i++) {
            while (!minCapitalHeap.isEmpty() && minCapitalHeap.peek()[0] <= currentCapital) {
                maxProfitHeap.offer(minCapitalHeap.poll()[1]);
            }

            // No affordable projects left to start
            if (maxProfitHeap.isEmpty()) {
                break;
            }

            // Pick the project with the maximum available profit
            currentCapital += maxProfitHeap.poll();
        }

        return (int) currentCapital;
    }
}