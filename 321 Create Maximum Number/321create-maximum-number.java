class Solution {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int m = nums1.length;
        int n = nums2.length;
        int[] best = new int[k];

        int start = Math.max(0, k - n);
        int end = Math.min(k, m);

        for (int i = start; i <= end; i++) {
            int[] sub1 = maxSubsequence(nums1, i);
            int[] sub2 = maxSubsequence(nums2, k - i);
            int[] candidate = merge(sub1, sub2, k);

            if (isGreater(candidate, 0, best, 0)) {
                best = candidate;
            }
        }

        return best;
    }

    private int[] maxSubsequence(int[] nums, int len) {
        int[] stack = new int[len];
        int top = -1;
        int toDrop = nums.length - len;

        for (int num : nums) {
            while (top >= 0 && stack[top] < num && toDrop > 0) {
                top--;
                toDrop--;
            }
            if (top + 1 < len) {
                stack[++top] = num;
            } else {
                toDrop--;
            }
        }

        return stack;
    }

    private int[] merge(int[] nums1, int[] nums2, int k) {
        int[] merged = new int[k];
        int i = 0;
        int j = 0;
        int idx = 0;

        while (idx < k) {
            if (isGreater(nums1, i, nums2, j)) {
                merged[idx++] = nums1[i++];
            } else {
                merged[idx++] = nums2[j++];
            }
        }

        return merged;
    }

    private boolean isGreater(int[] a, int i, int[] b, int j) {
        while (i < a.length && j < b.length && a[i] == b[j]) {
            i++;
            j++;
        }
        return j == b.length || (i < a.length && a[i] > b[j]);
    }
}