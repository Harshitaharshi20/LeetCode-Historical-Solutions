class Solution {
    public int findKthPositive(int[] arr, int k) {
        int currentNumber = 1;
        int i = 0;
        
        while (k > 0) {
            if (i < arr.length && arr[i] == currentNumber) {
                i++;
            } else {
                k--;
                if (k == 0) {
                    return currentNumber;
                }
            }
            currentNumber++;
        }
        
        return -1; 
    }
}