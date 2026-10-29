class Solution {
    public int hIndex(int[] citations) {
        java.util.Arrays.sort(citations);
        int n = citations.length;
        
        for (int i = 0; i < n; i++) {
            if (citations[n - 1 - i] < i + 1) {
                return i;
            }
        }
        return n;
    }
}