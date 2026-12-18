class Solution {
    public int missingNumber(int[] nums) {
        
        int realSum = 0;
        for(int num: nums) {
            realSum += num;
        }

        int n = nums.length;
        return n*(n+1)/2 - realSum;
    }
}
