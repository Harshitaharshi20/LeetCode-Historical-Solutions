class Solution {
    public int singleNumber(int[] nums) {
        int ones = 0;
        int twos = 0;
        
        for (int num : nums) {
            twos = twos ^ (ones & num);
             ones = ones ^ num;
            
            int common_mask_not_threes = ~(ones & twos);
            
            ones &= common_mask_not_threes;
            twos &= common_mask_not_threes;
        }
        
        return ones;
    }
}