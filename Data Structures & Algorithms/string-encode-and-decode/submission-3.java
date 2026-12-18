class Solution {

    public String encode(List<String> strs) {
        if (strs.isEmpty()) return Character.toString((char)257);
        String separator = Character.toString((char)258);

        return String.join(separator, strs);

    }

    public List<String> decode(String str) {

        if (str.length() == 1 && str.charAt(0) == (char)257) return new ArrayList<>();

        String separator = Character.toString((char)258);

        String[] stringsArray = str.split(separator);
        List<String> answer = new ArrayList<>();

        for(int i = 0; i < stringsArray.length ; i++) {
            answer.add(stringsArray[i]);
        }

        return answer;
    }
}
