class Solution {
    public int strongPasswordChecker(String password) {
        int n = password.length();

        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigit = false;
        for (int i = 0; i < n; i++) {
            char c = password.charAt(i);
            if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
        }

        int missingTypes = (hasLower ? 0 : 1) + (hasUpper ? 0 : 1) + (hasDigit ? 0 : 1);

        // Case 1: Length < 6 -> insertions can also fix missing types and repeats
        if (n < 6) {
            return Math.max(missingTypes, 6 - n);
        }

        // Collect lengths of repeating runs of length >= 3
        int replace = 0; // total replacements needed for runs if no deletions are used
        int mod0 = 0;    // runs with len % 3 == 0 -> 1 deletion saves 1 replacement
        int mod1 = 0;    // runs with len % 3 == 1 -> 2 deletions save 1 replacement

        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && password.charAt(j) == password.charAt(i)) {
                j++;
            }
            int len = j - i;
            if (len >= 3) {
                replace += len / 3;
                if (len % 3 == 0) {
                    mod0++;
                } else if (len % 3 == 1) {
                    mod1++;
                }
            }
            i = j;
        }

        // Case 2: 6 <= Length <= 20 -> only replacements needed (can overlap with missingTypes)
        if (n <= 20) {
            return Math.max(missingTypes, replace);
        }

        // Case 3: Length > 20 -> must delete `deletes = n - 20` characters first
        int deletes = n - 20;
        int remainingDeletes = deletes;

        // 1. Save 1 replacement per run with len % 3 == 0 using 1 deletion each
        int useMod0 = Math.min(remainingDeletes, mod0);
        replace -= useMod0;
        remainingDeletes -= useMod0;

        // 2. Save 1 replacement per run with len % 3 == 1 using 2 deletions each
        int useMod1 = Math.min(remainingDeletes / 2, mod1);
        replace -= useMod1;
        remainingDeletes -= useMod1 * 2;

        // 3. Every 3 remaining deletions saves 1 replacement on any remaining run (including len % 3 == 2)
        replace -= remainingDeletes / 3;

        // Any remaining replacements can cover missing character types
        int editsNeeded = Math.max(missingTypes, Math.max(0, replace));
        return deletes + editsNeeded;
    }
}