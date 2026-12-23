import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long totalAppeal = 0;
        long currentEndingAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            int prevPos = lastSeen[idx];

            // New substrings ending at i gain +1 distinct char for starts in (prevPos, i],
            // while starts in [0, prevPos] already counted this char earlier.
            currentEndingAppeal += (long) (i - prevPos);
            totalAppeal += currentEndingAppeal;

            lastSeen[idx] = i;
        }

        return totalAppeal;
    }
}