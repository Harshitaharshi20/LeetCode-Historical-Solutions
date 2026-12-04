import java.util.*;

class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) {
            return 0;
        }

        int n = routes.length;
        Map<Integer, List<Integer>> stopToBuses = new HashMap<>();
        for (int bus = 0; bus < n; bus++) {
            for (int stop : routes[bus]) {
                stopToBuses.computeIfAbsent(stop, k -> new ArrayList<>()).add(bus);
            }
        }
        if (!stopToBuses.containsKey(source) || !stopToBuses.containsKey(target)) {
            return -1;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] visitedBus = new boolean[n];
        Set<Integer> visitedStops = new HashSet<>();

        // Start with all buses available at the source stop
        for (int bus : stopToBuses.get(source)) {
            queue.offer(bus);
            visitedBus[bus] = true;
        }
        visitedStops.add(source);

        int busesTaken = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int currentBus = queue.poll();

                // Check every stop along this bus route
                for (int stop : routes[currentBus]) {
                    if (stop == target) {
                        return busesTaken;
                    }
                    if (visitedStops.contains(stop)) {
                        continue;
                    }
                    visitedStops.add(stop);

                    // Board any unvisited bus passing through this stop
                    for (int nextBus : stopToBuses.get(stop)) {
                        if (!visitedBus[nextBus]) {
                            visitedBus[nextBus] = true;
                            queue.offer(nextBus);
                        }
                    }
                }
            }
            busesTaken++;
        }

        return -1;
    }
}