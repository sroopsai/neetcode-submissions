class Solution {
    public List<List<String>> groupAnagrams(String[] words) {
       
        Map<String, List<String>> groupsMap = new HashMap<>();
        for(String word : words) {
            groupsMap.computeIfAbsent(sortedKey(word), k -> new ArrayList<>()).add(word)
;        }
        return new ArrayList<>(groupsMap.values());       
    }

    private String sortedKey(String word) {
        char[] toCharArray = word.toCharArray();
        Arrays.sort(toCharArray);
        return new String(toCharArray);
    }
}
