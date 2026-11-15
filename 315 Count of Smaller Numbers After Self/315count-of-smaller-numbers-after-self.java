import java.util.ArrayList;
import java.util.List;

class Solution {
    private int[] count;

    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        count = new int[n];
        int[] indices = new int[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        mergeSort(indices, 0, n - 1, nums);

        List<Integer> result = new ArrayList<>();
        for (int c : count) {
            result.add(c);
        }
        return result;
    }

    private void mergeSort(int[] indices, int left, int right, int[] nums) {
        if (left >= right) return;

        int mid = left + (right - left) / 2;
        mergeSort(indices, left, mid, nums);
        mergeSort(indices, mid + 1, right, nums);

        merge(indices, left, mid, right, nums);
    }

    private void merge(int[] indices, int left, int mid, int right, int[] nums) {
        int[] temp = new int[right - left + 1];
        int i = left;       // Left subarray pointer
        int j = mid + 1;    // Right subarray pointer
        int k = 0;          // Temp array pointer
        int rightCount = 0; // Counts how many elements from the right have been moved to the left

        while (i <= mid && j <= right) {
            if (nums[indices[j]] < nums[indices[i]]) {
                temp[k++] = indices[j++];
                rightCount++;
            } else {
                // Elements from the right subarray are smaller than nums[indices[i]]
                count[indices[i]] += rightCount;
                temp[k++] = indices[i++];
            }
        }

        // Finish remaining elements in the left subarray
        while (i <= mid) {
            count[indices[i]] += rightCount;
            temp[k++] = indices[i++];
        }

        // Finish remaining elements in the right subarray
        while (j <= right) {
            temp[k++] = indices[j++];
        }

        // Copy back to the original indices array
        for (int p = 0; p < temp.length; p++) {
            indices[left + p] = temp[p];
        }
    }
}