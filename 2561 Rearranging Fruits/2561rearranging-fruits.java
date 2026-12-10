import java.util.*;

class Solution {
    public long minCost(int[] basket1, int[] basket2) {
        Map<Integer, Integer> totalFreq = new HashMap<>();
        long minVal = Long.MAX_VALUE;

        for (int x : basket1) {
            totalFreq.put(x, totalFreq.getOrDefault(x, 0) + 1);
            minVal = Math.min(minVal, x);
        }
        for (int x : basket2) {
            totalFreq.put(x, totalFreq.getOrDefault(x, 0) + 1);
            minVal = Math.min(minVal, x);
        }

        for (int count : totalFreq.values()) {
            if (count % 2 != 0) {
                return -1L;
            }
        }

        Map<Integer, Integer> count1 = new HashMap<>();
        for (int x : basket1) {
            count1.put(x, count1.getOrDefault(x, 0) + 1);
        }

        List<Integer> toSwap = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : totalFreq.entrySet()) {
            int fruit = entry.getKey();
            int targetPerBasket = entry.getValue() / 2;
            int diff = Math.abs(count1.getOrDefault(fruit, 0) - targetPerBasket);
            for (int i = 0; i < diff; i++) {
                toSwap.add(fruit);
            }
        }
 
        Collections.sort(toSwap);
        long ans = 0L;
        int pairs = toSwap.size() / 2;

        for (int i = 0; i < pairs; i++) {
            long directSwap = toSwap.get(i);
            long viaMinSwap = 2L * minVal;
            ans += Math.min(directSwap, viaMinSwap);
        }

        return ans;
    }
}