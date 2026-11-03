import java.util.Arrays;

class Solution {
    
    private static class Job {
        int startTime, endTime, profit;

        Job(int startTime, int endTime, int profit) {
            this.startTime = startTime;
            this.endTime = endTime;
            this.profit = profit;
        }
    }

    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        Job[] jobs = new Job[n];
        
        for (int i = 0; i < n; i++) {
            jobs[i] = new Job(startTime[i], endTime[i], profit[i]);
        }
        
        Arrays.sort(jobs, (a, b) -> Integer.compare(a.startTime, b.startTime));
        
        int[] memo = new int[n];
        Arrays.fill(memo, -1);
        
        return solve(jobs, 0, memo);
    }
    
    private int solve(Job[] jobs, int index, int[] memo) {
        if (index == jobs.length) {
            return 0;
        }
        
        if (memo[index] != -1) {
            return memo[index];
        }
        
        int maxProfit = solve(jobs, index + 1, memo);
    
        int nextIndex = binarySearch(jobs, index);
        int currentProfit = jobs[index].profit + solve(jobs, nextIndex, memo);
        
        maxProfit = Math.max(maxProfit, currentProfit);
        
        return memo[index] = maxProfit;
    }

    private int binarySearch(Job[] jobs, int currentIndex) {
        int low = currentIndex + 1;
        int high = jobs.length - 1;
        int nextIndex = jobs.length;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (jobs[mid].startTime >= jobs[currentIndex].endTime) {
                nextIndex = mid;
                high = mid - 1; 
            } else {
                low = mid + 1;
            }
        }
        
        return nextIndex;
    }
}