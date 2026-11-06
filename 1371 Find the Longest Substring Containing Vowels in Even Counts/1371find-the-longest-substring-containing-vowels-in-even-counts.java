class Solution {
    public int findTheLongestSubstring(String s) {
        int[] pos = new int[32];
        for (int i = 1; i < 32; i++) {
            pos[i] = -2; 
        }
        pos[0] = -1;

        int mask = 0;
        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'a') {
                mask ^= (1 << 0);
            } else if (c == 'e') {
                mask ^= (1 << 1);
            } else if (c == 'i') {
                mask ^= (1 << 2);
            } else if (c == 'o') {
                mask ^= (1 << 3);
            } else if (c == 'u') {
                mask ^= (1 << 4);
            }

            if (pos[mask] != -2) {
                maxLength = Math.max(maxLength, i - pos[mask]);
            } else {
                pos[mask] = i;
            }
        }

        return maxLength;
    }
}