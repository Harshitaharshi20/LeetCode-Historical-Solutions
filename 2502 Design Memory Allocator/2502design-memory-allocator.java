class Allocator {
    private int[] memory;
    private int n;

    public Allocator(int n) {
        this.n = n;
        this.memory = new int[n]; // 0 represents free memory
    }
    
    public int allocate(int size, int mID) {
        int consecutiveFree = 0;
        int startIndex = -1;

        for (int i = 0; i < n; i++) {
            if (memory[i] == 0) {
                if (consecutiveFree == 0) {
                    startIndex = i;
                }
                consecutiveFree++;
                
                if (consecutiveFree == size) {
                    // Allocate memory
                    for (int j = startIndex; j <= i; j++) {
                        memory[j] = mID;
                    }
                    return startIndex;
                }
            } else {
                consecutiveFree = 0;
                startIndex = -1;
            }
        }
        return -1;
    }
    
    public int freeMemory(int mID) {
        int freedCount = 0;
        for (int i = 0; i < n; i++) {
            if (memory[i] == mID) {
                memory[i] = 0;
                freedCount++;
            }
        }
        return freedCount;
    }
}

/**
 * Your Allocator object will be instantiated and called as such:
 * Allocator obj = new Allocator(n);
 * int param_1 = obj.allocate(size,mID);
 * int param_2 = obj.freeMemory(mID);
 */