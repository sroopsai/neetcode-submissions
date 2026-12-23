class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        // result = nums[i-1] * nums[i+1] * prefix[i-1] * suffix[i+1];
        int[] pre = new int[n];
        int[] post= new int[n];
        pre[0] = 1;
        post[n-1] = 1;
        for(int i = 1; i < n; i++) {
            pre[i] = pre[i-1] * nums[i-1];
        }

        for(int j = n-2; j >= 0; j--) {
            post[j] = post[j+1] * nums[j+1];
        }

        int[] result = new int[n];
        for(int k = 0; k < n; k++) {
            result[k] = pre[k] * post[k];
        }
        return result;
    }
}  
