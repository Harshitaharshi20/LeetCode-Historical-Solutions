class Solution {
    public String shortestPalindrome(String s) {
        if (s == null || s.length() <= 1) {
            return s;
        }
        
        String rev = new StringBuilder(s).reverse().toString();
        String combined = s + "#" + rev;
        int n = combined.length();
        
        int[] pi = new int[n];
        int j = 0;
        
        for (int i = 1; i < n; i++) {
            while (j > 0 && combined.charAt(i) != combined.charAt(j)) {
                j = pi[j - 1];
            }
            if (combined.charAt(i) == combined.charAt(j)) {
                j++;
            }
            pi[i] = j;
        }
        
        int len = pi[n - 1];
        String add = rev.substring(0, s.length() - len);
        return add + s;
    }
}