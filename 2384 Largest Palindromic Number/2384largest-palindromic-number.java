class Solution {
    public String largestPalindromic(String num) {
        int[] count = new int[10];
        for (char c : num.toCharArray()) {
            count[c - '0']++;
        }
        
        StringBuilder left = new StringBuilder();
        
        // Build the left half using digits from 9 down to 0
        for (int i = 9; i >= 0; i--) {
            // Do not start with leading zeros
            if (i == 0 && left.length() == 0) {
                break;
            }
            
            int pairs = count[i] / 2;
            for (int p = 0; p < pairs; p++) {
                left.append(i);
            }
            count[i] %= 2; // Keep track of remaining single digit
        }
        
        // Find the largest middle digit
        char mid = '\0';
        for (int i = 9; i >= 0; i--) {
            if (count[i] > 0) {
                mid = (char) (i + '0');
                break;
            }
        }
        
        // Handle edge case where the result is empty (e.g., input was all zeros like "000")
        if (left.length() == 0) {
            return mid != '\0' ? String.valueOf(mid) : "0";
        }
        
        // Construct the final palindrome: left + mid + reversed(left)
        StringBuilder result = new StringBuilder(left);
        if (mid != '\0') {
            result.append(mid);
        }
        result.append(left.reverse());
        
        return result.toString();
    }
}