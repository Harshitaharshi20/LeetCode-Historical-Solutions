/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 1;
        int high = n;
        
        while (low < high) {
            int mid = low + (high - low) / 2;
            
            if (isBadVersion(mid)) {
                high = mid; // The first bad version could be mid or to its left
            } else {
                low = mid + 1; // The first bad version must be to the right
            }
        }
        
        return low;
    }
}