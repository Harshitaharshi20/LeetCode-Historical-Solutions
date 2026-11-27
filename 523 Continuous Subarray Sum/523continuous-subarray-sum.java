import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> remainderIndex = new HashMap<>();
        remainderIndex.put(0, -1);

        int prefixSum = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];
            int rem = prefixSum % k;
            if (rem < 0) {
                rem += k;
            }

            if (remainderIndex.containsKey(rem)) {
                int prevIndex = remainderIndex.get(rem);
    
                if (i - prevIndex >= 2) {
                    return true;
                }
            } else {
                remainderIndex.put(rem, i);
            }
        }

        return false;
    }
}