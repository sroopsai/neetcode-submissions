class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];
        
        int[] post = new int[n];

        Arrays.fill(pre, 1);
        Arrays.fill(post, 1);
        for(int i = 1; i < n; i++) {
            pre[i] = nums[i-1] * pre[i-1];
        }

        for(int j = n-2; j >= 0; j--) {
            post[j] = nums[j+1]*post[j+1];
        }

        int[] answer = new int[n];

        for(int k = 0; k < n; k++) {
            answer[k] = pre[k] * post[k];
        }

        return answer;
    }
}  
