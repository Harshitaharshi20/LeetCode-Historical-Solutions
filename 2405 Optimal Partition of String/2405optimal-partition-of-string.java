class Solution {
    public int partitionString(String s) {
        int count = 1;
        boolean[] seen = new boolean[26];
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int index = ch - 'a';
            
            if (seen[index]) {
                count++;
                java.util.Arrays.fill(seen, false);
            }
            
            seen[index] = true;
        }
        
        return count;
    }
}