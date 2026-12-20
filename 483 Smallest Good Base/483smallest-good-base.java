class Solution {
    public String smallestGoodBase(String n) {
        long num = Long.parseLong(n);
        
        // Maximum possible number of '1's minus 1 (since k >= 2, 2^60 > 10^18)
        int maxM = (int) (Math.log(num) / Math.log(2));
        
        // Check from largest m (smallest k) down to m = 1 (k = num - 1)
        for (int m = maxM; m >= 1; m--) {
            long left = 2;
            long right = (long) Math.pow(num, 1.0 / m) + 1;
            
            while (left <= right) {
                long mid = left + (right - left) / 2;
                
                // Compute 1 + mid + mid^2 + ... + mid^m safely without overflow
                long sum = 1;
                long cur = 1;
                boolean overflow = false;
                
                for (int i = 1; i <= m; i++) {
                    // Check if cur * mid would overflow long
                    if (cur > Long.MAX_VALUE / mid) {
                        overflow = true;
                        break;
                    }
                    cur *= mid;
                    if (sum > Long.MAX_VALUE - cur) {
                        overflow = true;
                        break;
                    }
                    sum += cur;
                }
                
                if (overflow || sum > num) {
                    right = mid - 1;
                } else if (sum < num) {
                    left = mid + 1;
                } else {
                    return Long.toString(mid);
                }
            }
        }
        
        // Fallback: n = (n - 1) + 1 in base (n - 1) is always "11"
        return Long.toString(num - 1);
    }
}