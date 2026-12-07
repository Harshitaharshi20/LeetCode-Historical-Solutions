class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {

                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                } else if (i > 0 && arr[i - 1] == '.') {
                    // Otherwise place it to the left if empty
                    arr[i - 1] = 'B';
                    buckets++;
                } else {
                    // No adjacent empty spot available
                    return -1;
                }
            }
        }

        return buckets;
    }
}