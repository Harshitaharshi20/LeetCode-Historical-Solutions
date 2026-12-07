import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        int n = heights.length;
        int[] answer = new int[n];
        
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            int visible = 0;

            while (!stack.isEmpty() && stack.peek() < heights[i]) {
                stack.pop();
                visible++;
            }

            if (!stack.isEmpty()) {
                visible++;
            }

            answer[i] = visible;
            stack.push(heights[i]);
        }

        return answer;
    }
}