import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class Solution {
    public long countGoodSubarrays(int[] nums) {
        int n = nums.length;
        int[] leftBound = new int[n];
        int[] rightBound = new int[n];

        // Strictly greater on the left -> [leftBound[i], i] has no element > nums[i]
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[i]) {
                stack.pop();
            }
            leftBound[i] = stack.isEmpty() ? 0 : stack.peek() + 1;
            stack.push(i);
        }

        // Greater or equal on the right -> [i, rightBound[i]] breaks ties to the left
        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                stack.pop();
            }
            rightBound[i] = stack.isEmpty() ? n - 1 : stack.peek() - 1;
            stack.push(i);
        }

        final int BITS = 30;
        int[][] prevBit = new int[n][BITS];
        int[][] nextBit = new int[n][BITS];

        int[] lastSeen = new int[BITS];
        Arrays.fill(lastSeen, -1);
        for (int i = 0; i < n; i++) {
            for (int b = 0; b < BITS; b++) {
                if (((nums[i] >>> b) & 1) == 1) {
                    lastSeen[b] = i;
                }
                prevBit[i][b] = lastSeen[b];
            }
        }

        int[] nextSeen = new int[BITS];
        Arrays.fill(nextSeen, n);
        for (int i = n - 1; i >= 0; i--) {
            for (int b = 0; b < BITS; b++) {
                if (((nums[i] >>> b) & 1) == 1) {
                    nextSeen[b] = i;
                }
                nextBit[i][b] = nextSeen[b];
            }
        }

        long ans = 0;
        for (int i = 0; i < n; i++) {
            int l = leftBound[i];
            int r = rightBound[i];

            for (int b = 0; b < BITS; b++) {
                if (((nums[i] >>> b) & 1) == 0) {
                    if (prevBit[i][b] != -1) {
                        l = Math.max(l, prevBit[i][b] + 1);
                    }
                    if (nextBit[i][b] != n) {
                        r = Math.min(r, nextBit[i][b] - 1);
                    }
                }
            }

            long leftCount = i - l + 1L;
            long rightCount = r - i + 1L;
            ans += leftCount * rightCount;
        }

        return ans;
    }
}