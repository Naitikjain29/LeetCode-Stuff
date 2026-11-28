class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        HashMap<Character,Integer> map = new HashMap<>();
        int i=0;
        int j=0;
        int max =0;
        while(j<n){
            char ch = s.charAt(j);
            map.put(ch,map.getOrDefault(ch,0)+1);
            while(map.get(ch)>1){
                char c = s.charAt(i);
                 map.put(c,map.getOrDefault(c,0)-1);
                if(map.get(s.charAt(i)) == 0){
                    map.remove(s.charAt(i));
                }
                i++;
               
                
            }
            max = Math.max(max,j-i+1);
            j++;
            
            
        }
        return max;
    }
}