import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

class FreqStack {
    private final Map<Integer, Integer> freq;
    private final Map<Integer, Deque<Integer>> group;
    private int maxFreq;

    public FreqStack() {
        this.freq = new HashMap<>();
        this.group = new HashMap<>();
        this.maxFreq = 0;
    }

    public void push(int val) {
        int nextFreq = freq.getOrDefault(val, 0) + 1;
        freq.put(val, nextFreq);

        if (nextFreq > maxFreq) {
            maxFreq = nextFreq;
        }

        group.computeIfAbsent(nextFreq, k -> new ArrayDeque<>()).push(val);
    }

    public int pop() {
        Deque<Integer> stack = group.get(maxFreq);
        int val = stack.pop();

        // Decrement the popped element's frequency
        freq.put(val, freq.get(val) - 1);

        // If no elements remain at maxFreq, step maxFreq down
        if (stack.isEmpty()) {
            maxFreq--;
        }

        return val;
    }
}