class Solution {
    public int climbStairs(int n) {
        int a = 1;
        if (n == 1) return a;
        int b = 2;
        int c;
        for(int i = 2; i < n; i++) {
            c = a + b;
            a = b;
            b = c;
        }

        return b;
    }
}
