class Solution {
    public int[] countBits(int n) {

        int[] count = new int[n+1];
        for(int i = 0; i < n+1; i++)
        {
            count[i] = hammingWeight(i);

        }

        return count;
    }

    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            count = count + (n&1);
            n = n>>1;
        }

        return count;
    }
}
