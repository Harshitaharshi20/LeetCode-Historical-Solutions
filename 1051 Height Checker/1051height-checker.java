class Solution {
    public int heightChecker(int[] heights) {
        int[] count = new int[101];
        for (int h : heights) {
            count[h]++;
        }

        int mismatches = 0;
        int currHeight = 0;

        for (int h : heights) {
            while (count[currHeight] == 0) {
                currHeight++;
            }
            if (currHeight != h) {
                mismatches++;
            }
            count[currHeight]--;
        }

        return mismatches;
    }
}