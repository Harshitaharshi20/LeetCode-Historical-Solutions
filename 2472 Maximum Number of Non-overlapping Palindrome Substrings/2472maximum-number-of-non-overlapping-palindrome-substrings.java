class Solution {
    public int maxPalindromes(String s, int k) {
        int n = s.length();
        int count = 0;
        int lastEnd = 0; // Earliest index we are allowed to start a new substring

        // Expand around each center i (odd length: center i; even length: centers i and i + 1)
        for (int i = 0; i < n; i++) {
            // 1. Odd-length palindromes centered at i
            int left = i;
            int right = i;
            while (left >= lastEnd && right < n && s.charAt(left) == s.charAt(right)) {
                if (right - left + 1 >= k) {
                    count++;
                    lastEnd = right + 1;
                    break; // No need to expand further; shorter valid palindrome already found
                }
                left--;
                right++;
            }

            // 2. Even-length palindromes centered between i and i + 1
            left = i;
            right = i + 1;
            while (left >= lastEnd && right < n && s.charAt(left) == s.charAt(right)) {
                if (right - left + 1 >= k) {
                    count++;
                    lastEnd = right + 1;
                    break;
                }
                left--;
                right++;
            }
        }

        return count;
    }
}