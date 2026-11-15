class Solution {
    public int countDigitOne(int n) {
        int count = 0;
        long i = 1; // Represents the current digit place (1, 10, 100, ...)
        
        while (i <= n) {
            long divider = i * 10;
            long higher = n / divider;
            long current = (n / i) % 10;
            long lower = n % i;
            
            if (current == 0) {
                count += higher * i;
            } else if (current == 1) {
                count += higher * i + lower + 1;
            } else {
                count += (higher + 1) * i;
            }
            
            // Prevent overflow for large values of i
            if (i > n / 10) {
                break;
            }
            i = divider;
        }
        
        return count;
    }
}