import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxFactor = 0;
        for (int[] item : items) {
            if (item[0] > maxFactor) {
                maxFactor = item[0];
            }
        }

        // Count occurrences of each factor
        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        // For each factor f, count how many other items have a multiple of f
        int[] gainByFactor = new int[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            if (freq[f] == 0) continue;
            int count = 0;
            for (int mult = f; mult <= maxFactor; mult += f) {
                count += freq[mult];
            }
            // Exclude self (i == j)
            gainByFactor[f] = Math.max(0, count - 1);
        }

        // Build [price, gain] pairs and sort by price ascending
        long[][] entries = new long[n][2];
        long minPrice = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            long price = items[i][1];
            entries[i][0] = price;
            entries[i][1] = gainByFactor[items[i][0]];
            if (price < minPrice) {
                minPrice = price;
            }
        }
        Arrays.sort(entries, Comparator.comparingLong(a -> a[0]));

        long remBudget = budget;
        long totalItems = 0;

        // Value-2 batch gives 2 items for `price`, so it beats `minPrice` per item whenever price < 2 * minPrice
        for (int i = 0; i < n; i++) {
            long price = entries[i][0];
            long gain = entries[i][1];

            if (price >= 2 * minPrice) {
                break;
            }
            if (gain > 0 && remBudget >= price) {
                long canBuy = Math.min(gain, remBudget / price);
                totalItems += canBuy * 2;
                remBudget -= canBuy * price;
            }
        }

        // Spend remaining budget on single items at the cheapest price
        if (remBudget >= minPrice) {
            totalItems += remBudget / minPrice;
        }

        return (int) totalItems;
    }
}