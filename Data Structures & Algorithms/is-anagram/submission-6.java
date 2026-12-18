class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        
        char[] sSort = s.toCharArray();
        char[] tSort = t.toCharArray();
        Arrays.sort(sSort); // O(nlogn), O(1) or O(n+m) -> SC
        Arrays.sort(tSort); // O(mlogm)
        return Arrays.equals(sSort, tSort);
    }
}
