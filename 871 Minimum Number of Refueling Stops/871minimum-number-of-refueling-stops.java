import java.util.PriorityQueue;
import java.util.Collections;

class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        
        int stops = 0;
        int currentMaxDistance = startFuel;
        int i = 0;
        int n = stations.length;

        while (currentMaxDistance < target) {
            while (i < n && stations[i][0] <= currentMaxDistance) {
                maxHeap.offer(stations[i][1]);
                i++;
            }
            
            if (maxHeap.isEmpty()) {
                return -1;
            }
            
            currentMaxDistance += maxHeap.poll();
            stops++;
        }
        
        return stops;
    }
}