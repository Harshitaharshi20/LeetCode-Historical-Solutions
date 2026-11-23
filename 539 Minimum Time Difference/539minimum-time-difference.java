import java.util.*;

class Solution {
    public int findMinDifference(List<String> timePoints) {
        int n = timePoints.size();
        int[] minutes = new int[n];

        for (int i = 0; i < n; i++) {
            String t = timePoints.get(i);
            int hours = Integer.parseInt(t.substring(0, 2));
            int mins = Integer.parseInt(t.substring(3, 5));
            minutes[i] = hours * 60 + mins;
        }

        Arrays.sort(minutes);

        int minDiff = Integer.MAX_VALUE;
        for (int i = 1; i < n; i++) {
            int diff = minutes[i] - minutes[i - 1];
            if (diff == 0) {
                return 0;
            }
            minDiff = Math.min(minDiff, diff);
        }

        // Wrap-around across midnight between last and first time point
        int wrapDiff = (1440 - minutes[n - 1]) + minutes[0];
        return Math.min(minDiff, wrapDiff);
    }
}