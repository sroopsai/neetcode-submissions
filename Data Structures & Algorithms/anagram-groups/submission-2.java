class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        
        for(String str : strs) {
            int[] chars = new int[26];
            for(char ch : str.toCharArray()) {
                chars[ch -'a']++;
            }
            StringBuilder sb = new StringBuilder();
            for(int i = 0; i < 26; i++) {
                sb.append('#').append(chars[i]);
            }

            String key = sb.toString();
            if (map.containsKey(key)) {
                List<String> strings = map.get(key);
                strings.add(str);
            } else {
                List<String> strings = new ArrayList<>();
                strings.add(str);
                map.put(key, strings);
            }

        }

       return new ArrayList<>(map.values());


    }
}
