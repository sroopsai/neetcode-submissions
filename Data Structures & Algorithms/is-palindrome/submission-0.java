class Solution {
    public boolean isPalindrome(String s) {
        ArrayList<Character> characters = new ArrayList<>();

        for(Character ch : s.toLowerCase().toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                characters.add(ch);
            }

        }

        int i = 0;
        int j = characters.size() - 1;
        while (i <= j) {
            if (characters.get(i) != characters.get(j)) {return false;}
            i++;
            j--;
        }

        return true;
    }
}
