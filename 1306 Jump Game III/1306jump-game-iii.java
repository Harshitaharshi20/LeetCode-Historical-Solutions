class Solution {
    public boolean canReach(int[] arr, int start) {
        if (start < 0 || start >= arr.length || arr[start] < 0) {
            return false;
        }

        // Found a zero
        if (arr[start] == 0) {
            return true;
        }

        // Mark as visited by negating the value
        arr[start] = -arr[start];

        // Try jumping forward and backward
        return canReach(arr, start + arr[start]) || canReach(arr, start - arr[start]);
    }
}