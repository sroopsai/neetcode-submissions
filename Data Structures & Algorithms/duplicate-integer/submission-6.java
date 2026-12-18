class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<Integer>();
        for(int i : nums) {

            
            seen.add(i);
        }
        return seen.size() < nums.length;
    }
}