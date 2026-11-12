class Solution {
    public int maxSum(int[] nums) {

        int[] maxDigitVal = new int[10];
        int maxSum = -1;
        
        for (int num : nums) {
            int maxD = getMaxDigit(num);
            
            if (maxDigitVal[maxD] > 0) {
                maxSum = Math.max(maxSum, maxDigitVal[maxD] + num);
            }
            
            // Update the maximum value for this maximum digit
            maxDigitVal[maxD] = Math.max(maxDigitVal[maxD], num);
        }
        
        return maxSum;
    }
    
    private int getMaxDigit(int n) {
        int maxD = 0;
        while (n > 0) {
            maxD = Math.max(maxD, n % 10);
            n /= 10;
        }
        return maxD;
    }
}