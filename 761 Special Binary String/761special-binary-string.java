import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public String makeLargestSpecial(String s) {
        int count = 0, i = 0;
        List<String> list = new ArrayList<>();
        
        for (int j = 0; j < s.length(); j++) {
            if (s.charAt(j) == '1') {
                count++;
            } else {
                count--;
            }
            
            if (count == 0) {
                String inner = makeLargestSpecial(s.substring(i + 1, j));
                list.add("1" + inner + "0");
                i = j + 1;
            }
        }
        
        list.sort(Collections.reverseOrder());
        
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            sb.append(str);
        }
        
        return sb.toString();
    }
}