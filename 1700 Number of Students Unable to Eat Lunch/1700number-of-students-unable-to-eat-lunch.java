class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int[] counts = new int[2];
        
        // Count the preferences of all students
        for (int student : students) {
            counts[student]++;
        }
        
        // Process each sandwich in the stack
        for (int i = 0; i < sandwiches.length; i++) {
            int sandwich = sandwiches[i];
            if (counts[sandwich] > 0) {
                counts[sandwich]--;
            } else {
                return counts[0] + counts[1];
            }
        }
        
        return 0; 
    }
}