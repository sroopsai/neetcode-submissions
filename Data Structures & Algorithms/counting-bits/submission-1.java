class Solution {
    public int[] countBits(int n) {
        int[] solution = new int[n + 1];
        for(int i = 0; i < n+1; i++) {
            solution[i] = countSetBits(i);
        }

        return solution;
    }
    int countSetBits(int n) {
        int setBits = 0;
        while(n != 0) {
            int bit = n & 1;
            setBits += bit;
            n = n >> 1;
        }
        return setBits;
    }
}
