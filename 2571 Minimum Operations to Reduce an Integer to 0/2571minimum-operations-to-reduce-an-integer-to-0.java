class Solution {
    public int minOperations(int n) {
        int ops = 0;
        while (n > 0) {
            // If the last two bits are "11", it's better to add 1 to create a carry
            if ((n & 3) == 3) {
                n++;
                ops++;
            } else if ((n & 1) == 1) {
                // If there's a single '1', subtract it
                ops++;
                n >>= 1;
            } else {
                // If it's '0', just shift right
                n >>= 1;
            }
        }
        return ops;
    }
}