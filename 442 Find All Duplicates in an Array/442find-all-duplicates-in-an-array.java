import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> duplicates = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            int value = Math.abs(nums[i]);
            int targetIndex = value - 1;

            if (nums[targetIndex] < 0) {
                duplicates.add(value);
            } else {
                nums[targetIndex] = -nums[targetIndex];
            }
        }

        return duplicates;
    }
}