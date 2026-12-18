class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> hm = new HashMap<>();
        int pair = target - nums[0];
        hm.put(pair, 0);

        for (int i = 1; i < nums.length; i++) {
            if (hm.containsKey(nums[i])) {
                return new int[]{ hm.get(nums[i]), i};
            }
            pair = target - nums[i];
            hm.put(pair, i);
        }

        return new int[]{-1, -1};
    }
}
