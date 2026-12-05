class Solution {
    public int maxAbsValExpr(int[] arr1, int[] arr2) {
        int n = arr1.length;
        int ans = 0;
        int[][] signs = {
            { 1,  1,  1},
            { 1, -1,  1},
            {-1,  1,  1},
            {-1, -1,  1}
        };

        for (int[] s : signs) {
            int maxVal = Integer.MIN_VALUE;
            int minVal = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                int cur = s[0] * arr1[i] + s[1] * arr2[i] + s[2] * i;
                if (cur > maxVal) {
                    maxVal = cur;
                }
                if (cur < minVal) {
                    minVal = cur;
                }
            }

            ans = Math.max(ans, maxVal - minVal);
        }

        return ans;
    }
}