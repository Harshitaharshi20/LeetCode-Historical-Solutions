import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {
        Map<String, String> map = new HashMap<>(knowledge.size() * 2);
        for (List<String> pair : knowledge) {
            map.put(pair.get(0), pair.get(1));
        }

        StringBuilder result = new StringBuilder(s.length());
        int n = s.length();
        int i = 0;

        while (i < n) {
            char c = s.charAt(i);
            if (c == '(') {
                int closeIdx = s.indexOf(')', i + 1);
                String key = s.substring(i + 1, closeIdx);
                result.append(map.getOrDefault(key, "?"));
                i = closeIdx + 1;
            } else {
                result.append(c);
                i++;
            }
        }

        return result.toString();
    }
}