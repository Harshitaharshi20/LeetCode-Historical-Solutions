class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] count = new int[101];

        // 1. Count occurrences of each value (0 to 100)
        for (int num : nums) {
            count[num]++;
        }

        int smallerSoFar = 0;
        for (int i = 0; i <= 100; i++) {
            int currentFreq = count[i];
            count[i] = smallerSoFar;
            smallerSoFar += currentFreq;
        }

        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            result[i] = count[nums[i]];
        }

        return result;
    }
}