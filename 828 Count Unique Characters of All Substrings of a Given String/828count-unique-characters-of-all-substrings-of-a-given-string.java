import java.util.Arrays;

class Solution {
    public int uniqueLetterString(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        int[] prevGap = new int[26];
        Arrays.fill(lastSeen, -1);

        int total = 0;
        int current = 0;

        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'A';

            // Number of valid start positions ending at or before i without a duplicate
            int newGap = i - lastSeen[idx];

            // Subtract the prior contribution of this character and add its new range
            current = current - prevGap[idx] + newGap;
            prevGap[idx] = newGap;
            lastSeen[idx] = i;

            total += current;
        }

        return total;
    }
}