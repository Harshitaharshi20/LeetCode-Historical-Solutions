class Solution {
    public boolean isUgly(int n) {
        // Base case: numbers less than or equal to 0 cannot be ugly
        if (n <= 0) {
            return false;
        }
        
        // Continuously divide by 2, 3, and 5
        int[] factors = {2, 3, 5};
        for (int factor : factors) {
            while (n % factor == 0) {
                n /= factor;
            }
        }
        
        // If n is reduced to 1, it's an ugly number
        return n == 1;
    }
}