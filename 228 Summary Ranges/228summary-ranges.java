import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            return result;
        }

        int i = 0;
        while (i < nums.length) {
            int start = nums[i];
            while (i + 1 < nums.length && (long)nums[i + 1] - nums[i] == 1) {
                i++;
            }
            
            int end = nums[i];
            if (start == end) {
                result.add(String.valueOf(start));
            } else {
                result.add(start + "->" + end);
            }
            
            i++;
        }
        
        return result;
    }
}