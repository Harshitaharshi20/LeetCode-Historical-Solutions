import java.util.*;

class Solution {
    public List<String> braceExpansionII(String expression) {
        Set<String> result = expand(expression);
        List<String> sorted = new ArrayList<>(result);
        Collections.sort(sorted);
        return sorted;
    }

    private Set<String> expand(String expr) {
        Set<String> unionSet = new HashSet<>();
        int depth = 0;
        int start = 0;

        // Split by top-level commas (outside any braces)
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == '{') {
                depth++;
            } else if (c == '}') {
                depth--;
            } else if (c == ',' && depth == 0) {
                unionSet.addAll(evaluateProduct(expr.substring(start, i)));
                start = i + 1;
            }
        }

        // Handle the last (or only) union branch
        unionSet.addAll(evaluateProduct(expr.substring(start)));
        return unionSet;
    }

    private Set<String> evaluateProduct(String part) {
        List<Set<String>> factors = new ArrayList<>();
        int i = 0;
        int n = part.length();

        while (i < n) {
            if (part.charAt(i) == '{') {
                int depth = 1;
                int j = i + 1;
                while (j < n && depth > 0) {
                    if (part.charAt(j) == '{') depth++;
                    else if (part.charAt(j) == '}') depth--;
                    j++;
                }
                // Recursively expand inside outer braces
                factors.add(expand(part.substring(i + 1, j - 1)));
                i = j;
            } else {
                // Single lowercase letter
                Set<String> single = new HashSet<>();
                single.add(String.valueOf(part.charAt(i)));
                factors.add(single);
                i++;
            }
        }

        // Cartesian product across all adjacent factors
        Set<String> product = new HashSet<>();
        product.add("");
        for (Set<String> factor : factors) {
            Set<String> next = new HashSet<>();
            for (String prefix : product) {
                for (String suffix : factor) {
                    next.add(prefix + suffix);
                }
            }
            product = next;
        }

        return product;
    }
}