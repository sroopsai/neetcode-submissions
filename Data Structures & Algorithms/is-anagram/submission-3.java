class Solution {
    public boolean isAnagram(String s, String t) {
        int[] alphabets = new int[26];
        int m = s.length();
        int n = t.length();
        if (m != n) return false;
        for(int i = 0; i < m; i++) {
            alphabets[s.charAt(i) - 'a']++;
            alphabets[t.charAt(i) - 'a']--;
        }

        for(int i : alphabets) {
            if (i != 0) return false;
        }

        return true;
    }
}
