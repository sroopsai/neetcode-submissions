class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums) {
            set.add(num);
        }

        int longest = 0;
        for(int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int length = 0;
            if (!set.contains(num-1)) {
                while (set.contains(num++)) {
                    length += 1;
                }
            }

            longest = Math.max(length, longest);
        }


        return longest;
    }
}
