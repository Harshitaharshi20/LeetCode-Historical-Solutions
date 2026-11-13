
import java.util.*;

class Solution {
    public int minOperations(int n, int m) {
        if (n == m) return isPrime(n) ? -1 : n;

        int digits = String.valueOf(n).length();
        int min = (int) Math.pow(10, digits - 1);
        int max = (int) Math.pow(10, digits);

        boolean[] prime = new boolean[max];
        Arrays.fill(prime, true);
        prime[0] = false;
        prime[1] = false;

        for (int i = 2; i * i < max; i++) {
            if (prime[i]) {
                for (int j = i * i; j < max; j += i) {
                    prime[j] = false;
                }
            }
        }

        if (prime[n] || prime[m]) return -1;

        long[] dist = new long[max];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq =
            new PriorityQueue<>(Comparator.comparingLong(a -> a[1]));

        dist[n] = n;
        pq.offer(new long[]{n, n});

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();

            int num = (int) curr[0];
            long cost = curr[1];

            if (cost != dist[num]) continue;

            if (num == m) return (int) cost;

            int place = 1;

            for (int i = 0; i < digits; i++) {
                int digit = (num / place) % 10;

                // Increase digit
                if (digit < 9) {
                    int next = num + place;

                    if (next < max && !prime[next]) {
                        long newCost = cost + next;

                        if (newCost < dist[next]) {
                            dist[next] = newCost;
                            pq.offer(new long[]{next, newCost});
                        }
                    }
                }

                // Decrease digit
                if (digit > 0) {
                    int next = num - place;

                    if (next >= min && !prime[next]) {
                        long newCost = cost + next;

                        if (newCost < dist[next]) {
                            dist[next] = newCost;
                            pq.offer(new long[]{next, newCost});
                        }
                    }
                }

                place *= 10;
            }
        }

        return -1;
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }

        return true;
    }
}
