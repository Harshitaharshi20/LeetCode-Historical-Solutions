import java.util.Arrays;

class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int n = intervals.length;
        int[][] starts = new int[n][2];

        for (int i = 0; i < n; i++) {
            starts[i][0] = intervals[i][0];
            starts[i][1] = i;
        }

        Arrays.sort(starts, (a, b) -> Integer.compare(a[0], b[0]));

        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            int target = intervals[i][1];
            int idx = lowerBound(starts, target);
            result[i] = (idx < n) ? starts[idx][1] : -1;
        }

        return result;
    }

    private int lowerBound(int[][] starts, int target) {
        int left = 0;
        int right = starts.length;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (starts[mid][0] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }
}