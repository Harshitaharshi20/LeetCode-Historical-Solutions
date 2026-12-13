class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();

        for (int i = 1; i < chars.length; i += 2) {
            char baseChar = chars[i - 1];
            int shiftBy = chars[i] - '0';
            chars[i] = (char) (baseChar + shiftBy);
        }

        return new String(chars);
    }
}