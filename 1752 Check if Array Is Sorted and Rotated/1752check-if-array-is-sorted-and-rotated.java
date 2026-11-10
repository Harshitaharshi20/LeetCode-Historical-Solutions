class Solution {
    public boolean check(int[] nums) {
        int count = 0;
        int n = nums.length;
        
        for (int i = 0; i < n; i++) {
            // Check for a drop in value, treating the array as circular
            if (nums[i] > nums[(i + 1) % n]) {
                count++;
            }
        }
        
        // If there is more than 1 drop, it's not a sorted and rotated array
        return count <= 1;
    }
}