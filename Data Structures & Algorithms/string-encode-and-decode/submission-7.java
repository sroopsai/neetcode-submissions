class Solution {

    public String encode(List<String> strs) {
        // weird cases
        // [] -> ""
        // [""] -> ["|"]
        // ["", ""] -> "||"
        // ["", "", ""] -> ""
        // ["Hello", "World"] -> ["Hello|World|"]
        StringBuilder sb = new StringBuilder();
        char delimiter = 256;
        for(String str : strs) {
            sb.append(str).append(delimiter);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {

        // weird cases
        // 
        char delimiter = 256;
        List<String> result = new ArrayList<>();
        int start = 0;
        for(int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == delimiter) {
                result.add(str.substring(start, i));
                start = i+1;
            }
        }

        return result;

    }
}
