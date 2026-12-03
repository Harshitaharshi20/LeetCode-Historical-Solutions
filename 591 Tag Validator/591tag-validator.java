import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public boolean isValid(String code) {
        Deque<String> stack = new ArrayDeque<>();
        int n = code.length();
        int i = 0;
        boolean hasRootTag = false;

        while (i < n) {
            // Once a root tag is opened and closed, nothing can follow outside it
            if (i > 0 && stack.isEmpty()) {
                return false;
            }

            if (code.startsWith("<![CDATA[", i)) {
                // CDATA is only valid inside an open tag
                if (stack.isEmpty()) {
                    return false;
                }
                int closeIdx = code.indexOf("]]>", i + 9);
                if (closeIdx < 0) {
                    return false;
                }
                i = closeIdx + 3;
            } else if (code.startsWith("</", i)) {
                int closeIdx = code.indexOf('>', i + 2);
                if (closeIdx < 0) {
                    return false;
                }
                String tagName = code.substring(i + 2, closeIdx);
                if (!isValidTagName(tagName) || stack.isEmpty() || !stack.peek().equals(tagName)) {
                    return false;
                }
                stack.pop();
                i = closeIdx + 1;
            } else if (code.charAt(i) == '<') {
                int closeIdx = code.indexOf('>', i + 1);
                if (closeIdx < 0) {
                    return false;
                }
                String tagName = code.substring(i + 1, closeIdx);
                if (!isValidTagName(tagName)) {
                    return false;
                }
                stack.push(tagName);
                hasRootTag = true;
                i = closeIdx + 1;
            } else {
                // Plain text outside any tag is invalid
                if (stack.isEmpty()) {
                    return false;
                }
                i++;
            }
        }

        return hasRootTag && stack.isEmpty();
    }

    private boolean isValidTagName(String tag) {
        if (tag.length() < 1 || tag.length() > 9) {
            return false;
        }
        for (int j = 0; j < tag.length(); j++) {
            char c = tag.charAt(j);
            if (c < 'A' || c > 'Z') {
                return false;
            }
        }
        return true;
    }
}