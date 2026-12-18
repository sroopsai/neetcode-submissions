class Solution {
    public boolean isPalindrome(String s) {

        int len = s.length();

        int i = 0;
        int j = len - 1;
        s = s.toLowerCase();
        while (i < j) {
            
            char leftChar = s.charAt(i);
            char rightChar = s.charAt(j);

            if ((leftChar < 'a' || leftChar > 'z') && (leftChar < '0' || leftChar > '9') ) {
                i++;
                continue;
            } 

            if ((rightChar < 'a' || rightChar > 'z') && (rightChar < '0' || rightChar > '9')) {
                j--;
                continue;
            }

            if (rightChar != leftChar) return false;

            i++;
            j--;

        } 

        return true;
    }


}
