import java.util.PriorityQueue;

class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {
        int n = servers.length;
        int m = tasks.length;
        int[] ans = new int[m];

        PriorityQueue<int[]> freeServers = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        PriorityQueue<int[]> busyServers = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        // Initially, all servers are free
        for (int i = 0; i < n; i++) {
            freeServers.offer(new int[] { servers[i], i });
        }

        int currentTime = 0;

        for (int j = 0; j < m; j++) {
            // Time cannot be less than the task's arrival time j
            currentTime = Math.max(currentTime, j);

            if (freeServers.isEmpty()) {
                currentTime = Math.max(currentTime, busyServers.peek()[0]);
            }

            while (!busyServers.isEmpty() && busyServers.peek()[0] <= currentTime) {
                int[] busyServer = busyServers.poll();
                // busyServer: [freeTime, weight, index]
                freeServers.offer(new int[] { busyServer[1], busyServer[2] });
            }

            // Assign the current task to the best available server
            int[] server = freeServers.poll();
            ans[j] = server[1]; // Store the server index

            // Push this server into the busy heap with its new free time
            int freeTime = currentTime + tasks[j];
            busyServers.offer(new int[] { freeTime, server[0], server[1] });
        }

        return ans;
    }
}