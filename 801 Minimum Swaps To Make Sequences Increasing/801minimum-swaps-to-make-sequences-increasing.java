class Solution {
    public int minSwap(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int keep = 0; // min swaps up to i without swapping at i
        int swap = 1; // min swaps up to i with swapping at i

        for (int i = 1; i < n; i++) {
            int prevKeep = keep;
            int prevSwap = swap;
            keep = Integer.MAX_VALUE;
            swap = Integer.MAX_VALUE;

            // Case 1: Both sequences are already strictly increasing in order
            if (nums1[i - 1] < nums1[i] && nums2[i - 1] < nums2[i]) {
                keep = Math.min(keep, prevKeep);
                swap = Math.min(swap, prevSwap + 1);
            }

            // Case 2: Cross-elements allow strictly increasing order via one swap
            if (nums1[i - 1] < nums2[i] && nums2[i - 1] < nums1[i]) {
                keep = Math.min(keep, prevSwap);
                swap = Math.min(swap, prevKeep + 1);
            }
        }

        return Math.min(keep, swap);
    }
}