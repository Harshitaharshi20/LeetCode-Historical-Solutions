class Solution {
    public int minFlips(int a, int b, int c) {
        int diff = (a | b) ^ c;
        int extraFlips = (a & b) & ((a | b) ^ c);
        
        return Integer.bitCount(diff) + Integer.bitCount(extraFlips);
    }
}