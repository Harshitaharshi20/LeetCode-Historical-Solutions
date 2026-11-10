import java.util.ArrayList;
import java.util.List;

class Solution {
    public int minMoves(int[] nums, int k) {
        List<Integer> arr = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                arr.add(i);
            }
        }
        
        int n = arr.size();
        long[] prefixSum = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefixSum[i + 1] = prefixSum[i] + arr.get(i);
        }
        
        long minCost = Long.MAX_VALUE;
        for (int i = 0; i <= n - k; i++) {
            int j = i + k - 1;
            int mid = i + (k / 2);
            long median = arr.get(mid);
            long leftCost = (median * (mid - i + 1)) - (prefixSum[mid + 1] - prefixSum[i]);
            long rightCost = (prefixSum[j + 1] - prefixSum[mid + 1]) - (median * (j - mid));
            
            long totalCost = leftCost + rightCost;
            long k1 = k / 2;
            long k2 = (k - 1) / 2;
            totalCost -= k1 * (k1 + 1) / 2 + k2 * (k2 + 1) / 2;
            
            minCost = Math.min(minCost, totalCost);
        }
        
        return (int) minCost;
    }
}