import java.util.HashMap;
import java.util.Map;

class Solution {
    public int medianOfUniquenessArray(int[] nums) {
        int n = nums.length;
        long totalSubarrays = (long) n * (n + 1) / 2;
        // Smaller median index (1-based) when there are two choices
        long targetRank = (totalSubarrays + 1) / 2;

        int low = 1;
        int high = n;
        int answer = n;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (countAtMostKDistinct(nums, mid) >= targetRank) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return answer;
    }

    private long countAtMostKDistinct(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        long count = 0;

        for (int right = 0; right < nums.length; right++) {
            freq.put(nums[right], freq.getOrDefault(nums[right], 0) + 1);

            while (freq.size() > k) {
                int leftVal = nums[left];
                int updated = freq.get(leftVal) - 1;
                if (updated == 0) {
                    freq.remove(leftVal);
                } else {
                    freq.put(leftVal, updated);
                }
                left++;
            }

            // All subarrays ending at `right` with start index in [left, right]
            count += (right - left + 1L);
        }

        return count;
    }
}