import java.util.*;

class Solution {
    public int maximumInvitations(int[] favorite) {
        int n = favorite.length;
        int[] inDegree = new int[n];
        
        for (int i = 0; i < n; i++) {
            inDegree[favorite[i]]++;
        }
        
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        int[] chainLen = new int[n];
        Arrays.fill(chainLen, 1);
        
        while (!queue.isEmpty()) {
            int u = queue.poll();
            int v = favorite[u]; // u points to its favorite v
            chainLen[v] = Math.max(chainLen[v], chainLen[u] + 1);
            if (--inDegree[v] == 0) {
                queue.offer(v);
            }
        }
        
        int maxCycleLen = 0;
        int twoCycleInvitations = 0;
    
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i] && inDegree[i] > 0) {
                // Traverse the cycle
                int current = i;
                int cycleLen = 0;
                List<Integer> cycleNodes = new ArrayList<>();
                
                while (!visited[current]) {
                    visited[current] = true;
                    cycleNodes.add(current);
                    current = favorite[current];
                }
            
                for (int idx = 0; idx < cycleNodes.size(); idx++) {
                    if (cycleNodes.get(idx) == current) {
                        cycleLen = cycleNodes.size() - idx;
                        break;
                    }
                }
                
                if (cycleLen == 2) {
                    int uNode = current;
                    int vNode = favorite[current];
                    twoCycleInvitations += chainLen[uNode] + chainLen[vNode];
                } else {
                    maxCycleLen = Math.max(maxCycleLen, cycleLen);
                }
            }
        }
        
        return Math.max(maxCycleLen, twoCycleInvitations);
    }
}