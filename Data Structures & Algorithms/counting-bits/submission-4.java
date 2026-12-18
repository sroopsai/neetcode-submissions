class Solution {
    public int[] countBits(int n) {
        int[] count = new int[n + 1];
        for(int i = 0; i < count.length; i++) {
            count[i] = count[i/2] + (i & 1);
        }
        return count;
    }
}
