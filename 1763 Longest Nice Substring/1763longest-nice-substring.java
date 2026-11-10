class Solution {
    public String longestNiceSubstring(String s) {
        if (s == null || s.length() < 2) {
            return "";
        }
        
        char[] chars = s.toCharArray();
        boolean[] present = new boolean[128];
        
        // Mark all characters present in the current string
        for (char c : chars) {
            present[c] = true;
        }
        
        // Check every character to see if its counterpart exists
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            char counterpart = Character.isLowerCase(c) ? Character.toUpperCase(c) : Character.toLowerCase(c);
            
            if (!present[counterpart]) {
                String left = longestNiceSubstring(s.substring(0, i));
                String right = longestNiceSubstring(s.substring(i + 1));
                
                return left.length() >= right.length() ? left : right;
            }
        }
        
        // If no violations were found, the whole string is nice
        return s;
    }
}