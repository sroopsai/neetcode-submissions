class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;
        s = s.toLowerCase();
        while (i < j) {
            int iChar = s.charAt(i);
            int jChar = s.charAt(j);
            if (!((iChar >= 'a' && iChar <= 'z') || (iChar >= '0' && iChar <= '9'))) {
                i++;
                continue;
            } 
            if (!((jChar >= 'a' && jChar <= 'z') || (jChar >= '0' && jChar <= '9'))) {
                j--;
                continue;
            } 

            if (iChar != jChar) return false;
            i++;
            j--;

        }

        return true;
    }
}
