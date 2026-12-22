import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (freq[idx] == 0) {
                distinct++;
            }
            freq[idx]++;
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(freq);

        int toRemove = distinct - k;
        int deletions = 0;

        for (int i = 0; i < 26 && toRemove > 0; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                toRemove--;
            }
        }

        return deletions;
    }
}