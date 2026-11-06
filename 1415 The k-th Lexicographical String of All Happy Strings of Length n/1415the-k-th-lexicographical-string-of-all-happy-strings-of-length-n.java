class Solution {
    private String result = "";
    private int count = 0;

    public String getHappyString(int n, int k) {
        backtrack(n, k, new StringBuilder());
        return result;
    }

    private boolean backtrack(int n, int k, StringBuilder current) {
        // Base case: if the string has reached length n
        if (current.length() == n) {
            count++;
            if (count == k) {
                result = current.toString();
                return true; // Found the k-th string, stop searching
            }
            return false;
        }

        // Try characters 'a', 'b', 'c' in lexicographical order
        for (char ch : new char[]{'a', 'b', 'c'}) {
            // A happy string cannot have two adjacent characters equal
            if (current.length() > 0 && current.charAt(current.length() - 1) == ch) {
                continue;
            }

            current.append(ch);
            if (backtrack(n, k, current)) {
                return true; // Propagate the stop signal
            }
            current.deleteCharAt(current.length() - 1); // Backtrack
        }

        return false;
    }
}