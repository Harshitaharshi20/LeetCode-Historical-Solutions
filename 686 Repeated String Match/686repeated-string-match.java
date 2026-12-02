class Solution {
    public int repeatedStringMatch(String a, String b) {
        int minRepeats = (b.length() + a.length() - 1) / a.length();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < minRepeats; i++) {
            sb.append(a);
        }

        // Case 1: exact length coverage (k repeats)
        if (sb.indexOf(b) != -1) {
            return minRepeats;
        }

        // Case 2: boundary overlap / shifted start (k + 1 repeats)
        sb.append(a);
        if (sb.indexOf(b) != -1) {
            return minRepeats + 1;
        }

        // Case 3: extra boundary margin (k + 2 repeats)
        sb.append(a);
        if (sb.indexOf(b) != -1) {
            return minRepeats + 2;
        }

        return -1;
    }
}