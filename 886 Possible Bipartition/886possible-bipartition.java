import java.util.*;

class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        
        for (int[] dislike : dislikes) {
            int u = dislike[0];
            int v = dislike[1];
            graph.get(u).add(v);
            graph.get(v).add(u); 
        }
        
        int[] color = new int[n + 1];
        
        for (int i = 1; i <= n; i++) {
            if (color[i] == 0) {
                if (!bfsCheck(i, graph, color)) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    private boolean bfsCheck(int start, List<List<Integer>> graph, int[] color) {
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        color[start] = 1;
        
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            
            for (int neighbor : graph.get(curr)) {
                if (color[neighbor] == color[curr]) {
                    return false;
                }
                if (color[neighbor] == 0) {
                    color[neighbor] = -color[curr];
                    queue.offer(neighbor);
                }
            }
        }
        
        return true;
    }
}