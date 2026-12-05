class Solution {
    public boolean isRationalEqual(String s, String t) {
        long[] fracS = toFraction(s);
        long[] fracT = toFraction(t);
        return fracS[0] == fracT[0] && fracS[1] == fracT[1];
    }

    private long[] toFraction(String str) {
        int dotIdx = str.indexOf('.');
        int parenIdx = str.indexOf('(');

        String intPart = (dotIdx == -1) ? str : str.substring(0, dotIdx);
        String nonRep = "";
        String rep = "";

        if (dotIdx != -1) {
            if (parenIdx == -1) {
                nonRep = str.substring(dotIdx + 1);
            } else {
                nonRep = str.substring(dotIdx + 1, parenIdx);
                rep = str.substring(parenIdx + 1, str.length() - 1);
            }
        }

        long intVal = intPart.isEmpty() ? 0 : Long.parseLong(intPart);
        long nonRepVal = nonRep.isEmpty() ? 0 : Long.parseLong(nonRep);
        int k = nonRep.length();
        long pow10k = pow10(k);

        long num;
        long den;

        if (!rep.isEmpty()) {
            long repVal = Long.parseLong(rep);
            int m = rep.length();
            long repDenFactor = pow10(m) - 1;

            den = pow10k * repDenFactor;
            num = (intVal * pow10k + nonRepVal) * repDenFactor + repVal;
        } else {
            den = pow10k;
            num = intVal * pow10k + nonRepVal;
        }

        long g = gcd(num, den);
        return new long[]{num / g, den / g};
    }

    private long pow10(int exp) {
        long res = 1;
        for (int i = 0; i < exp; i++) {
            res *= 10;
        }
        return res;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long tmp = a % b;
            a = b;
            b = tmp;
        }
        return a;
    }
}