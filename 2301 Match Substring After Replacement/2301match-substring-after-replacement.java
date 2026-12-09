class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        boolean[][] canMap = new boolean[128][128];

        // A character in sub can always stay as itself (zero replacements)
        for (int c = 0; c < 128; c++) {
            canMap[c][c] = true;
        }

        // Record allowed single-step replacements [old_i, new_i]
        for (char[] pair : mappings) {
            canMap[pair[0]][pair[1]] = true;
        }

        // Check every contiguous substring of s of length m
        for (int i = 0; i <= n - m; i++) {
            boolean matches = true;
            for (int j = 0; j < m; j++) {
                char fromSub = sub.charAt(j);
                char inS = s.charAt(i + j);
                if (!canMap[fromSub][inS]) {
                    matches = false;
                    break;
                }
            }
            if (matches) {
                return true;
            }
        }

        return false;
    }
}