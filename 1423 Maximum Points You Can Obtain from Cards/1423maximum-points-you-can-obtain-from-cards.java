class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int totalSum = 0;
        
        // Step 1: Calculate the total sum of all cards
        for (int point : cardPoints) {
            totalSum += point;
        }
        
        // If k equals the number of cards, we take all of them
        if (k == n) {
            return totalSum;
        }
        
        int windowSize = n - k;
        int currentWindowSum = 0;
        
        // Step 2: Compute the sum of the first window of size (n - k)
        for (int i = 0; i < windowSize; i++) {
            currentWindowSum += cardPoints[i];
        }
        
        int minWindowSum = currentWindowSum;
        
        // Step 3: Slide the window across the rest of the array
        for (int i = windowSize; i < n; i++) {
            currentWindowSum += cardPoints[i] - cardPoints[i - windowSize];
            minWindowSum = Math.min(minWindowSum, currentWindowSum);
        }
        
        // Step 4: Max score is total sum minus the minimum subarray sum
        return totalSum - minWindowSum;
    }
}