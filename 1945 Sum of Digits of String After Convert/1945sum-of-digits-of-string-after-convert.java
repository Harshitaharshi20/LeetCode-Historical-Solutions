class Solution {
    public int getLucky(String s, int k) {
        // Step 1: Convert the string into its initial numeric representation as a string of digits
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            sb.append((c - 'a' + 1));
        }
        
        String current = sb.toString();
        
        // Step 2 & 3: Perform the sum of digits transformation k times
        for (int i = 0; i < k; i++) {
            int sum = 0;
            for (int j = 0; j < current.length(); j++) {
                sum += current.charAt(j) - '0';
            }
            current = String.valueOf(sum);
        }
        
        return Integer.parseInt(current);
    }
}