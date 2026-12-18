class Solution {
    public boolean isAnagram(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (m != n) return false;

        int[] frequencies = new int[26];

        for(int i = 0 ; i < m; i++) {
            frequencies[s.charAt(i) - 'a']++;
            frequencies[t.charAt(i) - 'a']--;
        }

        for(int frequency : frequencies) {
            if (frequency != 0) return false;
        }

        return true;
        
    }
}
