class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // store element - count(element)
        Map<Integer, Integer> map = new HashMap<>();

        for(int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());
        list.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        List<Integer> result = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry : list.subList(0, k)) {
            result.add(entry.getKey());
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
