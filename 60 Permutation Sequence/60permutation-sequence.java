import java.util.ArrayList;
import java.util.List;

class Solution {
    public String getPermutation(int n, int k) {
        int factorial = 1;
        List<Integer> numbers = new ArrayList<>();
        
        // 1. Initialize the numbers list [1, 2, ..., n] and compute (n-1)!
        for (int i = 1; i < n; i++) {
            factorial *= i;
            numbers.add(i);
        }
        numbers.add(n);
        
        // Convert k to 0-indexed
        k--;
        
        StringBuilder sb = new StringBuilder();
        
        while (true) {
            // Find the index of the current digit
            int index = k / factorial;
            sb.append(numbers.get(index));
            numbers.remove(index);
            
            // If no numbers are left, we are done
            if (numbers.isEmpty()) {
                break;
            }
            
            // Update k and the factorial for the next position
            k %= factorial;
            factorial /= numbers.size();
        }
        
        return sb.toString();
    }
}