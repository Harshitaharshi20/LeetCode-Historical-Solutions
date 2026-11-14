import java.util.*;

class Solution {
    // HashMap to memoize results for each substring starting at index 'start'
    private Map<Integer, List<String>> memo = new HashMap<>();
    private Set<String> wordSet;

    public List<String> wordBreak(String s, List<String> wordDict) {
        wordSet = new HashSet<>(wordDict);
        memo.clear();
        return dfs(s, 0);
    }

    private List<String> dfs(String s, int start) {
        // If results for this substring are already computed, return them
        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> validSentences = new ArrayList<>();
        
        // Base case: if we reach the end of the string, return a list with an empty string
        if (start == s.length()) {
            validSentences.add("");
            return validSentences;
        }

        // Try every possible end index for the current word
        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);
            
            if (wordSet.contains(word)) {
                // Recursively find valid sentences for the remaining substring
                List<String> subSentences = dfs(s, end);
                
                for (String sub : subSentences) {
                    // Combine the current word and the remaining sentence
                    if (sub.isEmpty()) {
                        validSentences.add(word);
                    } else {
                        validSentences.add(word + " " + sub);
                    }
                }
            }
        }

        // Memoize and return the result
        memo.put(start, validSentences);
        return validSentences;
    }
}