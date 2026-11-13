import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(1, n, k, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int start, int n, int k, List<Integer> current, List<List<Integer>> result) {
        // Base case: if the combination is of size k, add a copy of it to the result
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i <= n - (k - current.size()) + 1; i++) {
            current.add(i);                  // Choose
            backtrack(i + 1, n, k, current, result); // Explore
            current.remove(current.size() - 1); // Un-choose (Backtrack)
        }
    }
}