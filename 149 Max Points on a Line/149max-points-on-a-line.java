import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) {
            return n;
        }
        
        int maxPointsOnLine = 1;
        
        for (int i = 0; i < n; i++) {
            Map<String, Integer> slopeMap = new HashMap<>();
            int duplicates = 0;
            int localMax = 0;
            
            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];
                
                // If points are identical
                if (dx == 0 && dy == 0) {
                    duplicates++;
                    continue;
                }
                
                int gcd = gcd(dx, dy);
                dx /= gcd;
                dy /= gcd;
                
                // Normalize signs for consistency
                if (dx < 0) {
                    dx = -dx;
                    dy = -dy;
                } else if (dx == 0) {
                    dy = Math.abs(dy);
                }
                
                String slopeKey = dx + "," + dy;
                int count = slopeMap.getOrDefault(slopeKey, 0) + 1;
                slopeMap.put(slopeKey, count);
                localMax = Math.max(localMax, count);
            }
            
            // Total points on line = max points with same slope + duplicates of point i + point i itself
            maxPointsOnLine = Math.max(maxPointsOnLine, localMax + duplicates + 1);
        }
        
        return maxPointsOnLine;
    }
    
    // Helper method to find Greatest Common Divisor using Euclidean algorithm
    private int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }
}