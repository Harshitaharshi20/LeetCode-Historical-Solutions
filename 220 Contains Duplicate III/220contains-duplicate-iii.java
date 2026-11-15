import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        if (valueDiff < 0) return false;
        
        Map<Long, Long> buckets = new HashMap<>();
        long bucketSize = (long) valueDiff + 1;
        
        for (int i = 0; i < nums.length; i++) {
            long bucketId = getBucketId(nums[i], bucketSize);
            
            // Check if the bucket itself already has a number
            if (buckets.containsKey(bucketId)) {
                return true;
            }
            
            // Check the neighboring lower bucket for any value within range
            if (buckets.containsKey(bucketId - 1) && Math.abs(nums[i] - buckets.get(bucketId - 1)) <= valueDiff) {
                return true;
            }
            
            // Check the neighboring upper bucket for any value within range
            if (buckets.containsKey(bucketId + 1) && Math.abs(nums[i] - buckets.get(bucketId + 1)) <= valueDiff) {
                return true;
            }
            
            // Put current element in its bucket
            buckets.put(bucketId, (long) nums[i]);
            
            // Remove the element that is outside the sliding window indexDiff
            if (i >= indexDiff) {
                long oldBucketId = getBucketId(nums[i - indexDiff], bucketSize);
                buckets.remove(oldBucketId);
            }
        }
        
        return false;
    }
    
    private long getBucketId(long num, long bucketSize) {
        return num < 0 ? (num + 1) / bucketSize - 1 : num / bucketSize;
    }
}