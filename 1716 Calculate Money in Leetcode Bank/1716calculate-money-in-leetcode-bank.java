class Solution {
    public int totalMoney(int n) {
        int weeks = n / 7;
        int days = n % 7;

        // Sum of full weeks:
        // Week 1 = 1+2+3+4+5+6+7 = 28
        // Week k = 28 + 7*(k-1)
        int total = weeks * 28 + 7 * (weeks * (weeks - 1)) / 2;

        // Remaining days start at (weeks + 1) and increment by 1 each day
        int start = weeks + 1;
        total += days * start + (days * (days - 1)) / 2;

        return total;
    }
}