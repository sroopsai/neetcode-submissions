class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int res = 0 ^ nums[0];
        for(int i = 1; i < nums.length; i++) {
            res ^= (i ^ nums[i]);
        }

        return res ^ n;
    }
}
