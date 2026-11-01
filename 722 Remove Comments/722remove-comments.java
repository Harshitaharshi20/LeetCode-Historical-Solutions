import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> removeComments(String[] source) {
        List<String> result = new ArrayList<>();
        StringBuilder newRow = new StringBuilder();
        boolean inBlockComment = false;

        for (String line : source) {
            int i = 0;
            if (!inBlockComment) {
                newRow.setLength(0); 
            }

            while (i < line.length()) {
                if (!inBlockComment && i + 1 < line.length() && line.charAt(i) == '/' && line.charAt(i + 1) == '*') {
                    inBlockComment = true;
                    i++; // Skip '*'
                } else if (inBlockComment && i + 1 < line.length() && line.charAt(i) == '*' && line.charAt(i + 1) == '/') {
                    inBlockComment = false;
                    i++; // Skip '/'
                } else if (!inBlockComment && i + 1 < line.length() && line.charAt(i) == '/' && line.charAt(i + 1) == '/') {
                    break; 
                } else if (!inBlockComment) {
                    newRow.append(line.charAt(i));
                }
                i++;
            }

            if (!inBlockComment && newRow.length() > 0) {
                result.add(newRow.toString());
            }
        }

        return result;
    }
}