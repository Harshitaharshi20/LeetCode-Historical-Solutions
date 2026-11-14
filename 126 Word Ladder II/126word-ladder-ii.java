import java.util.*;

class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        List<List<String>> res = new ArrayList<>();
        if (!dict.contains(endWord)) {
            return res;
        }

        // Remove beginWord from dict if present to avoid self-loops
        dict.remove(beginWord);

        // Map to store distance of each word from beginWord
        Map<String, Integer> distances = new HashMap<>();
        // Map to store graph connections (child -> list of parents for shortest paths)
        Map<String, List<String>> map = new HashMap<>();

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        distances.put(beginWord, 0);

        boolean found = false;
        int step = 0;

        // BFS to find all shortest paths structure
        while (!queue.isEmpty() && !found) {
            int size = queue.size();
            step++;
            Set<String> visitedInThisLevel = new HashSet<>();

            for (int i = 0; i < size; i++) {
                String curr = queue.poll();
                int currDist = distances.get(curr);

                char[] chars = curr.toCharArray();
                for (int j = 0; j < chars.length; j++) {
                    char originalChar = chars[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == originalChar) continue;
                        chars[j] = c;
                        String nextWord = new String(chars);

                        if (nextWord.equals(endWord)) {
                            found = true;
                        }

                        if (dict.contains(nextWord)) {
                            // If it's the first time we visit this word, add to queue
                            if (!distances.containsKey(nextWord)) {
                                distances.put(nextWord, currDist + 1);
                                queue.offer(nextWord);
                                visitedInThisLevel.add(nextWord);
                            }

                            // If this word is reached via a shortest path, record the parent
                            if (distances.get(nextWord) == currDist + 1) {
                                map.putIfAbsent(nextWord, new ArrayList<>());
                                map.get(nextWord).add(curr);
                            }
                        }
                    }
                    chars[j] = originalChar;
                }
            }
            // Remove visited words of this level from dict to prevent cross-level cycles
            dict.removeAll(visitedInThisLevel);
        }

        // DFS to backtrack and build all paths from endWord to beginWord
        if (found) {
            List<String> path = new ArrayList<>();
            path.add(endWord);
            dfs(endWord, beginWord, map, path, res);
        }

        return res;
    }

    private void dfs(String curr, String beginWord, Map<String, List<String>> map, List<String> path, List<List<String>> res) {
        if (curr.equals(beginWord)) {
            List<String> reversePath = new ArrayList<>(path);
            Collections.reverse(reversePath);
            res.add(reversePath);
            return;
        }

        if (!map.containsKey(curr)) return;

        for (String parent : map.get(curr)) {
            path.add(parent);
            dfs(parent, beginWord, map, path, res);
            path.remove(path.size() - 1); // backtrack
        }
    }
}