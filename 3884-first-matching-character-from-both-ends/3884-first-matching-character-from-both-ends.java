class Solution {
    public int firstMatchingIndex(String s) {
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            char b = s.charAt(s.length() - i - 1);
            if (a == b) {
                return i;
            }
        }
        return -1;
    }
}
