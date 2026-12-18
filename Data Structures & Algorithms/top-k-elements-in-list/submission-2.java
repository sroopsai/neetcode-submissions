class Solution {
   public int[] topKFrequent(int[] nums, int k) {


        Map<Integer, Integer> map = new HashMap<>();

        Arrays.stream(nums).forEach(num -> map.put(num, map.getOrDefault(num, 0) + 1));

        return map.entrySet().stream().sorted((e1, e2) -> e2.getValue() - e1.getValue()).limit(k).mapToInt(Map.Entry::getKey).toArray();


    }
}
