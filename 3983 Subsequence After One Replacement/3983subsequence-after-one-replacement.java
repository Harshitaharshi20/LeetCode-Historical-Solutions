class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int[] pref = new int[n + 1];
        pref[0] = 0;
        for (int i = 0; i < n; i++) {
            int prevPos = pref[i];
            if (prevPos == -1) {
                pref[i + 1] = -1;
                continue;
            }
            int idx = findNext(t, s.charAt(i), prevPos);
            pref[i + 1] = (idx == -1) ? -1 : idx + 1;
        }
        if (pref[n] != -1) {
            return true;
        }
        int[] suff = new int[n + 1];
        suff[n] = m;
        for (int i = n - 1; i >= 0; i--) {
            int nextBound = suff[i + 1];
            if (nextBound == -1) {
                suff[i] = -1;
                continue;
            }
            int idx = findPrev(t, s.charAt(i), nextBound - 1);
            suff[i] = idx;
        }

        for (int i = 0; i < n; i++) {
            int leftEnd = pref[i];       
            int rightStart = suff[i + 1]; 
            if (leftEnd != -1 && rightStart != -1 && leftEnd <= rightStart - 1) {
                return true;
            }
        }

        return false;
    }

    private int findNext(String t, char target, int fromIndex) {
        for (int j = fromIndex; j < t.length(); j++) {
            if (t.charAt(j) == target) {
                return j;
            }
        }
        return -1;
    }

    private int findPrev(String t, char target, int toIndex) {
        for (int j = toIndex; j >= 0; j--) {
            if (t.charAt(j) == target) {
                return j;
            }
        }
        return -1;
    }
}