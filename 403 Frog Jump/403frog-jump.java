import java.util.*;

class Solution {
    public boolean canCross(int[] stones) {
        int n = stones.length;

        if (stones[1] != 1) {
            return false;
        }

        Map<Integer, Set<Integer>> dp = new HashMap<>();

        for (int stone : stones) {
            dp.put(stone, new HashSet<>());
        }

        dp.get(0).add(0);

        for (int i = 0; i < n; i++) {
            int position = stones[i];

            for (int jump : dp.get(position)) {
                for (int nextJump = jump - 1;
                     nextJump <= jump + 1; nextJump++) {

                    if (nextJump <= 0) {
                        continue;
                    }

                    int nextPosition = position + nextJump;

                    if (dp.containsKey(nextPosition)) {
                        dp.get(nextPosition).add(nextJump);
                    }
                }
            }
        }

        return !dp.get(stones[n - 1]).isEmpty();
    }
}
