class Solution {
    public int firstMatchingIndex(String s) {
        int min = Integer.MAX_VALUE;

        for(int i=0;i<s.length();i++){
            char a = s.charAt(i);
            char b = s.charAt(s.length()-i-1);
            if(a==b){
                min=Math.min(min,i);
            }
        }

        if(min == Integer.MAX_VALUE) return -1;

        return min;
    }
}