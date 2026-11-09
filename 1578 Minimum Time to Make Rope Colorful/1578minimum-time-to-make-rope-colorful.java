class Solution {
    public int minCost(String colors, int[] neededTime) {
        int totalTime = 0;
        int n = colors.length();
        
        int maxTime = neededTime[0];
        int groupSum = neededTime[0];
        
        for (int i = 1; i < n; i++) {
            if (colors.charAt(i) == colors.charAt(i - 1)) {
                groupSum += neededTime[i];
                maxTime = Math.max(maxTime, neededTime[i]);
            } else {
                totalTime += (groupSum - maxTime);
                
                groupSum = neededTime[i];
                maxTime = neededTime[i];
            }
        }
        totalTime += (groupSum - maxTime);
        
        return totalTime;
    }
}