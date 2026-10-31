class Solution {
    public int countSubstrings(String s) {
        int count = 0;
        
        for (int i = 0; i < s.length(); i++) {
            count += expandAndCount(s, i, i);
            count += expandAndCount(s, i, i + 1);
        }
        
        return count;
    }
    
    private int expandAndCount(String s, int left, int right) {
        int palindromes = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            palindromes++;
            left--;
            right++;
        }
        return palindromes;
    }
}