class Solution {
    public int numTimesAllBlue(int[] flips) {
        int ans = 0;
        int maxIndex = 0;
        
        for (int i = 0; i < flips.length; i++) {
            maxIndex = Math.max(maxIndex, flips[i]);
            if (maxIndex == i + 1) {
                ans++;
            }
        }
        
        return ans;
    }
}