import java.util.*;

class Solution {
    public String nearestPalindromic(String n) {
        int len = n.length();
        long num = Long.parseLong(n);

        Set<Long> candidates = new HashSet<>();

        // Boundary cases: 99...9 (length - 1) and 100...01 (length + 1)
        candidates.add((long) Math.pow(10, len - 1) - 1);
        candidates.add((long) Math.pow(10, len) + 1);

        // Left-half prefix candidates: prefix - 1, prefix, prefix + 1
        int halfLen = (len + 1) / 2;
        long prefix = Long.parseLong(n.substring(0, halfLen));

        for (long delta = -1; delta <= 1; delta++) {
            long p = prefix + delta;
            if (p < 0) continue;

            String palStr = buildPalindrome(p, len % 2 == 1);
            if (!palStr.isEmpty()) {
                candidates.add(Long.parseLong(palStr));
            }
        }

        long best = -1;
        long bestDiff = Long.MAX_VALUE;

        for (long cand : candidates) {
            if (cand == num) continue; // Cannot return n itself

            long diff = Math.abs(cand - num);
            if (diff < bestDiff || (diff == bestDiff && cand < best)) {
                bestDiff = diff;
                best = cand;
            }
        }

        return String.valueOf(best);
    }

    private String buildPalindrome(long leftHalf, boolean isOddLength) {
        String left = Long.toString(leftHalf);
        StringBuilder sb = new StringBuilder(left);
        int startIndex = isOddLength ? left.length() - 2 : left.length() - 1;

        for (int i = startIndex; i >= 0; i--) {
            sb.append(left.charAt(i));
        }
        return sb.toString();
    }
}