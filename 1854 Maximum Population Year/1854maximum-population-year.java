class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] yearChanges = new int[2051];
        
        for (int[] log : logs) {
            int birth = log[0];
            int death = log[1];
            yearChanges[birth]++;
            yearChanges[death]--;
        }
        
        int maxPopulation = 0;
        int currentPopulation = 0;
        int earliestYear = 1950;
        
        for (int year = 1950; year <= 2050; year++) {
            currentPopulation += yearChanges[year];
            
            if (currentPopulation > maxPopulation) {
                maxPopulation = currentPopulation;
                earliestYear = year;
            }
        }
        
        return earliestYear;
    }
}