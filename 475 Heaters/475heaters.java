import java.util.Arrays;

class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(heaters);
        int minRadius = 0;

        for (int house : houses) {
            int idx = Arrays.binarySearch(heaters, house);

            if (idx >= 0) {
                continue;
            }
            int insertionPoint = -(idx + 1);

            int distLeft = (insertionPoint > 0)
                    ? house - heaters[insertionPoint - 1]
                    : Integer.MAX_VALUE;

            int distRight = (insertionPoint < heaters.length)
                    ? heaters[insertionPoint] - house
                    : Integer.MAX_VALUE;

            int closestHeaterDist = Math.min(distLeft, distRight);
            minRadius = Math.max(minRadius, closestHeaterDist);
        }

        return minRadius;
    }
}