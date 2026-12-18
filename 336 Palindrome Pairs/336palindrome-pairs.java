import java.util.*;

class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
        List<List<Integer>> res = new ArrayList<>();
        if (words == null || words.length < 2) {
            return res;
        }

        Map<String, Integer> revIndex = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            revIndex.put(new StringBuilder(words[i]).reverse().toString(), i);
        }

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            int len = word.length();

            for (int cut = 0; cut <= len; cut++) {
                String prefix = word.substring(0, cut);
                String suffix = word.substring(cut);

                if (isPalindrome(prefix)) {
                    Integer j = revIndex.get(suffix);
                    if (j != null && j != i) {
                        res.add(Arrays.asList(j, i));
                    }
                }

                if (cut < len && isPalindrome(suffix)) {
                    Integer j = revIndex.get(prefix);
                    if (j != null && j != i) {
                        res.add(Arrays.asList(i, j));
                    }
                }
            }
        }

        return res;
    }

    private boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }
}