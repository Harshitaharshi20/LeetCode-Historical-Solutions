import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        // The 0-th row is always [1]
        row.add(1);
        
        for (int i = 1; i <= rowIndex; i++) {
            // Add a placeholder 1 at the end of the current row
            row.add(1);
            // Update values from right to left to avoid overwriting needed values
            for (int j = i - 1; j > 0; j--) {
                row.set(j, row.get(j) + row.get(j - 1));
            }
        }
        
        return row;
    }
}