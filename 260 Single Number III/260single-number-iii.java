class Solution {
    public int[] singleNumber(int[] nums) {
        int xorAll = 0;
        for (int num : nums) {
            xorAll ^= num;
        }

        // Isolate the lowest set bit where the two unique numbers differ
        int diffBit = xorAll & -xorAll;

        int groupA = 0;
        int groupB = 0;
        for (int num : nums) {
            if ((num & diffBit) == 0) {
                groupA ^= num;
            } else {
                groupB ^= num;
            }
        }

        return new int[]{groupA, groupB};
    }
}