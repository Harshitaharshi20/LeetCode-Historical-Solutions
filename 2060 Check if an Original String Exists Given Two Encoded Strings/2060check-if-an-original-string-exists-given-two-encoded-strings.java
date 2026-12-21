import java.util.HashMap;
import java.util.Map;

class Solution {
    private String s1;
    private String s2;
    private Map<Long, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.memo = new HashMap<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (i == n1 && j == n2) {
            return diff == 0;
        }

        long key = (((long) i) << 32) | (((long) j) << 16) | (diff + 2000L);
        Boolean cached = memo.get(key);
        if (cached != null) {
            return cached;
        }

        boolean ans = false;

        if (diff == 0) {
            if (i < n1 && j < n2 && Character.isLetter(s1.charAt(i)) && Character.isLetter(s2.charAt(j))) {
                if (s1.charAt(i) == s2.charAt(j)) {
                    ans = dfs(i + 1, j + 1, 0);
                }
            } else {
                if (i < n1 && Character.isDigit(s1.charAt(i))) {
                    for (int[] opt : digitOptions(s1, i)) {
                        if (dfs(opt[0], j, opt[1])) {
                            ans = true;
                            break;
                        }
                    }
                }
                if (!ans && j < n2 && Character.isDigit(s2.charAt(j))) {
                    for (int[] opt : digitOptions(s2, j)) {
                        if (dfs(i, opt[0], -opt[1])) {
                            ans = true;
                            break;
                        }
                    }
                }
            }
        } else if (diff > 0) {
            if (j < n2) {
                if (Character.isLetter(s2.charAt(j))) {
                    ans = dfs(i, j + 1, diff - 1);
                } else {
                    for (int[] opt : digitOptions(s2, j)) {
                        if (dfs(i, opt[0], diff - opt[1])) {
                            ans = true;
                            break;
                        }
                    }
                }
            }
        } else { // diff < 0
            if (i < n1) {
                if (Character.isLetter(s1.charAt(i))) {
                    ans = dfs(i + 1, j, diff + 1);
                } else {
                    for (int[] opt : digitOptions(s1, i)) {
                        if (dfs(opt[0], j, diff + opt[1])) {
                            ans = true;
                            break;
                        }
                    }
                }
            }
        }

        memo.put(key, ans);
        return ans;
    }

    // Returns pairs of [nextIndex, totalWildcardLength] for consecutive digits starting at idx
    private java.util.List<int[]> digitOptions(String s, int idx) {
        java.util.List<int[]> res = new java.util.ArrayList<>();
        int n = s.length();
        // Collect consecutive digits (at most 3 per constraints)
        int end = idx;
        while (end < n && Character.isDigit(s.charAt(end))) {
            end++;
        }
        // Generate all ways to partition s.substring(idx, end) into numbers and sum them
        collectPartitions(s, idx, end, 0, res);
        return res;
    }

    private void collectPartitions(String s, int pos, int end, int currentSum, java.util.List<int[]> res) {
        if (pos == end) {
            res.add(new int[]{end, currentSum});
            return;
        }
        int num = 0;
        for (int k = pos; k < end; k++) {
            num = num * 10 + (s.charAt(k) - '0');
            collectPartitions(s, k + 1, end, currentSum + num, res);
        }
    }
}