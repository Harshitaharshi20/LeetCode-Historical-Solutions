import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return 0;
        }

        // Sort intervals by their end time in ascending order
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[1]));

        int removals = 0;
        int prevEnd = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            int start = intervals[i][0];
            int end = intervals[i][1];

            // Note: intervals touching at a point (start == prevEnd) are non-overlapping
            if (start < prevEnd) {
                // Overlap detected: remove the current interval (it ends at or after prevEnd)
                removals++;
            } else {
                // No overlap: keep this interval and advance prevEnd
                prevEnd = end;
            }
        }

        return removals;
    }
}