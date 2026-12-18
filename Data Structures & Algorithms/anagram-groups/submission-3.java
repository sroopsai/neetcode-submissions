class Solution {
   public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramGroups = new HashMap<>();
        for (String str : strs) {
            StringBuilder sb = new StringBuilder();
            int[] arr = new int[26];
            for (char ch : str.toCharArray()) {
                arr[ch - 'a']++;
            }
            for (int i : arr) {
                sb.append('#');
                sb.append(i);
            }
            if (anagramGroups.containsKey(sb.toString())) {
                List<String> value = anagramGroups.get(sb.toString());
                value.add(str);

            } else {
                anagramGroups.put(sb.toString(), new ArrayList<>(List.of(str)));
            }
        }

        return new ArrayList<>(anagramGroups.values());
    }

}
