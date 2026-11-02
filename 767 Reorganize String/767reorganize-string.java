class Solution {
    public String reorganizeString(String s) {
        int n = s.length();
        int[] count = new int[26];
        
        // Step 1: Count frequencies of each character
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        
        // Step 2: Find the character with the maximum frequency
        int maxFreq = 0, letter = 0;
        for (int i = 0; i < 26; i++) {
            if (count[i] > maxFreq) {
                maxFreq = count[i];
                letter = i;
            }
        }
        
        // Step 3: Check if rearrangement is possible
        if (maxFreq > (n + 1) / 2) {
            return "";
        }
        
        char[] res = new char[n];
        int idx = 0;
        
        // Step 4: Place the most frequent character first at even indices
        while (count[letter] > 0) {
            res[idx] = (char) (letter + 'a');
            idx += 2;
            count[letter]--;
        }
        
        // Step 5: Place the remaining characters
        for (int i = 0; i < 26; i++) {
            while (count[i] > 0) {
                if (idx >= n) {
                    idx = 1; // Wrap around to odd indices
                }
                res[idx] = (char) (i + 'a');
                idx += 2;
                count[i]--;
            }
        }
        
        return new String(res);
    }
}