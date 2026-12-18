class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        if (nums.length == 0) return 0;
        for(int num : nums) {
            set.add(num);
        }
        int longest = 1;

        for(int num : nums) {
            int length = 1;

        
            if (!set.contains(num-1)) {
                while (set.contains(num+length)) {
                    length += 1;
                }
            }

            longest = Math.max(length, longest);
        }

        return longest;
    }
}
