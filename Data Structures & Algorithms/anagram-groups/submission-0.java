class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        int[] frequencies = new int[26];
        for(String s : strs) {
            StringBuilder sb = new StringBuilder();
            Arrays.fill(frequencies, 0);
            for(char ch : s.toCharArray()) {
                frequencies[ch - 'a']++;
            }

            for(int freq : frequencies) {
                sb.append("#");
                sb.append(freq);
            }
            String key = sb.toString();
            if (map.containsKey(key)) map.get(key).add(s);
            else {
                List<String> newList = new ArrayList<>();
                newList.add(s);
                map.put(key, newList);
            }
        }

        return new ArrayList<>(map.values());
    }
}
