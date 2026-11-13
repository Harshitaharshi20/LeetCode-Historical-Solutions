class Solution {
    public String countAndSay(int n) {
        if (n <= 0) return "";
        
        // Base case
        String current = "1";
        
        // Generate the sequence iteratively from 2 to n
        for (int i = 2; i <= n; i++) {
            StringBuilder nextString = new StringBuilder();
            int length = current.length();
            int j = 0;
            
            while (j < length) {
                char c = current.charAt(j);
                int count = 0;
                
                // Count consecutive identical characters
                while (j < length && current.charAt(j) == c) {
                    count++;
                    j++;
                }
                
                // Append the count followed by the character
                nextString.append(count).append(c);
            }
            
            current = nextString.toString();
        }
        
        return current;
    }
}