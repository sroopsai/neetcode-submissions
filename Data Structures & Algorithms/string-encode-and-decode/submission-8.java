class Solution {

    public String encode(List<String> strs) {
 // weird cases
        // [] -> ""
        // [""] -> ["|"] -> ["0|"]
        // ["", ""] -> "||"
        // ["", "", ""] -> ""
        // ["Hello", "World"] -> ["Hello|World|"]
        StringBuilder sb = new StringBuilder();
        char delimiter = 256;
        for(String str : strs) {
            sb.append(str.length()).append(delimiter).append(str);

           // sb.append(str).append(delimiter);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
 // weird cases
        // 
        char delimiter = 256;
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != delimiter) {
                j++;
            }
            int length = Integer.parseInt(str.substring(i, j)) ;
            i = j+1;
            
            result.add(str.substring(i, i + length));
            i = i + length;
        }

        return result;
    }
}
