class Solution {
    public int maxDistance(String s, int k) {
        int north = 0, south = 0, east = 0, west = 0;
        int maxDist = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'N') north++;
            else if (c == 'S') south++;
            else if (c == 'E') east++;
            else if (c == 'W') west++;

            // Current prefix length is (i + 1)
            int steps = i + 1;

            // Net displacement along vertical and horizontal axes
            int vertNet = Math.abs(north - south);
            int horizNet = Math.abs(east - west);

            // Base Manhattan distance without any changes
            int baseDist = vertNet + horizNet;

            // Total "wasted" (canceling) steps in the first (i + 1) moves
            int wastedSteps = steps - baseDist;

            // Each allowed change on a canceling step gains +2 Manhattan distance
            int usableChanges = Math.min(k, wastedSteps / 2);
            int currentMax = baseDist + 2 * usableChanges;

            maxDist = Math.max(maxDist, currentMax);
        }

        return maxDist;
    }
}