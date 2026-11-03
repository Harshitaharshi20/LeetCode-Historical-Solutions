import java.util.*;

class Solution {
    public boolean splitArraySameAverage(int[] nums) {
        int n = nums.length;
        if (n == 1) return false;
        
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        for (int i = 0; i < n; i++) {
            nums[i] = nums[i] * n - sum;
        }
        
        int n1 = n / 2;
        int n2 = n - n1;
    
        Set<Integer>[] sums1 = new HashSet[n1 + 1];
        for (int i = 0; i <= n1; i++) sums1[i] = new HashSet<>();
        sums1[0].add(0);
        
        for (int i = 0; i < n1; i++) {
            int num = nums[i];
            for (int len = i; len >= 0; len--) {
                if (sums1[len].isEmpty()) continue;
                for (int s : sums1[len]) {
                    sums1[len + 1].add(s + num);
                }
            }
        }
        
        for (int len = 1; len <= n1; len++) {
            if ((sum * len) % n == 0 && sums1[len].contains(0)) {
                return true;
            }
        }
        
        Set<Integer>[] sums2 = new HashSet[n2 + 1];
        for (int i = 0; i <= n2; i++) sums2[i] = new HashSet<>();
        sums2[0].add(0);
        
        for (int i = 0; i < n2; i++) {
            int num = nums[n1 + i];
            for (int len = i; len >= 0; len--) {
                if (sums2[len].isEmpty()) continue;
                for (int s : sums2[len]) {
                    sums2[len + 1].add(s + num);
                }
            }
        }
        
        for (int len = 1; len <= n2; len++) {
            if ((sum * len) % n == 0 && sums2[len].contains(0)) {
                return true;
            }
        }
        
        for (int len1 = 1; len1 <= n1; len1++) {
            for (int len2 = 1; len2 <= n2; len2++) {
                int totalLen = len1 + len2;
                if (totalLen == n) continue; 
                
                if ((sum * totalLen) % n == 0) {
                    for (int s1 : sums1[len1]) {
                        int target = -s1;
                        if (sums2[len2].contains(target)) {
                            return true;
                        }
                    }
                }
            }
        }
        
        return false;
    }
} 