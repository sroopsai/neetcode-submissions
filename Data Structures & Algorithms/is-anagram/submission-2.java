class Solution {
    public boolean isAnagram(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (m != n) return false;
        int[] alphacount = new int[26];
        for(int i = 0; i < m; i++) {
            alphacount[s.charAt(i) - 'a']++;
            alphacount[t.charAt(i) - 'a']--;
        }

        for(int i = 0; i < 26; i++) {
            if (alphacount[i] != 0) return false;
        }

        return true;
    }
}
