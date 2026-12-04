import java.util.Arrays;

class Solution {
    public boolean reorderedPowerOf2(int n) {
        int[] targetCount = countDigits(n);
        
        for (int i = 0; i <= 30; i++) {
            int powerOfTwo = 1 << i;
            if (Arrays.equals(targetCount, countDigits(powerOfTwo))) {
                return true;
            }
        }
        return false;
    }

    private int[] countDigits(int num) {
        int[] freq = new int[10];
        while (num > 0) {
            freq[num % 10]++;
            num /= 10;
        }
        return freq;
    }
}