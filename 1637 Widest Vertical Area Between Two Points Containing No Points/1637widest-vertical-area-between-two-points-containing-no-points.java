import java.util.Arrays;

class Solution {
    public int maxWidthOfVerticalArea(int[][] points) {
        // Step 1: Extract and sort the x-coordinates
        int[] xCoordinates = new int[points.length];
        for (int i = 0; i < points.length; i++) {
            xCoordinates[i] = points[i][0];
        }
        
        Arrays.sort(xCoordinates);
        
        // Step 2: Find the maximum difference between adjacent x-coordinates
        int maxWidth = 0;
        for (int i = 1; i < xCoordinates.length; i++) {
            int currentWidth = xCoordinates[i] - xCoordinates[i - 1];
            maxWidth = Math.max(maxWidth, currentWidth);
        }
        
        return maxWidth;
    }
}