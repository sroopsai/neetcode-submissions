class Solution {
    public int[] countBits(int n) {
        int[] r = new int[n+1];
        for(int i = 0; i <= n; i++) {
            r[i] = r[i/2] + (i&1);
        }

        return r;
    }
}
