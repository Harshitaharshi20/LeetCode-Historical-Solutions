import java.util.*;

class RandomizedCollection {
    private List<Integer> list;
    private Map<Integer, Set<Integer>> idxMap;
    private Random rand;

    public RandomizedCollection() {
        list = new ArrayList<>();
        idxMap = new HashMap<>();
        rand = new Random();
    }

    public boolean insert(int val) {
        boolean notPresent = !idxMap.containsKey(val) || idxMap.get(val).isEmpty();
        idxMap.computeIfAbsent(val, k -> new LinkedHashSet<>()).add(list.size());
        list.add(val);
        return notPresent;
    }

    public boolean remove(int val) {
        if (!idxMap.containsKey(val) || idxMap.get(val).isEmpty()) {
            return false;
        }

        // Pick one index of val to remove
        Set<Integer> valIndices = idxMap.get(val);
        int removeIdx = valIndices.iterator().next();
        valIndices.remove(removeIdx);

        int lastIdx = list.size() - 1;
        int lastVal = list.get(lastIdx);

        // Swap the last element into removeIdx if removeIdx isn't already the last element
        if (removeIdx != lastIdx) {
            list.set(removeIdx, lastVal);
            Set<Integer> lastValIndices = idxMap.get(lastVal);
            lastValIndices.remove(lastIdx);
            lastValIndices.add(removeIdx);
        }

        // Remove the last element from the list
        list.remove(lastIdx);

        // Clean up empty sets if needed
        if (valIndices.isEmpty()) {
            idxMap.remove(val);
        }

        return true;
    }

    public int getRandom() {
        int randomIdx = rand.nextInt(list.size());
        return list.get(randomIdx);
    }
}