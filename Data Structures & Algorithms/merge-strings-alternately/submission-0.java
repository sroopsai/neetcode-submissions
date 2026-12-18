class Solution {
    public String mergeAlternately(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        char[] result = new char[m + n];
        int miniLength = Math.min(m, n); 
        int i = 0;
        int j = 0;
        for(int k = 0; k < 2*miniLength; k++) {
            if (k % 2 == 0) {
                result[k] = word1.charAt(i); 
                i++;
            } else {
                result[k] = word2.charAt(j);
                j++;
            }
        }

        int maxiLength = Math.max(m, n);
        if (m == maxiLength) {
            for(int k = 2*miniLength; k < m + n; k++) {
                result[k] = word1.charAt(i);
                i++;
            }
        } 

        if (n == maxiLength) {
            for(int k = 2*miniLength; k < m + n; k++) {
                result[k] = word2.charAt(j);
                j++;
            }
        }

        return new String(result);
        
    }
}