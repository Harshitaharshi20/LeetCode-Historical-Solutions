import java.util.HashSet;

class Solution {
    public int minDeletions(String s) {
        // Step 1: Count the frequency of each character
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        
        HashSet<Integer> seenFrequencies = new HashSet<>();
        int deletions = 0;
        
        // Step 2: Iterate through each frequency and ensure uniqueness
        for (int i = 0; i < 26; i++) {
            while (freq[i] > 0 && seenFrequencies.contains(freq[i])) {
                freq[i]--; // Delete a character
                deletions++; // Count the deletion
            }
            // Add the unique frequency (if greater than 0) to the set
            if (freq[i] > 0) {
                seenFrequencies.add(freq[i]);
            }
        }
        
        return deletions;
    }
}