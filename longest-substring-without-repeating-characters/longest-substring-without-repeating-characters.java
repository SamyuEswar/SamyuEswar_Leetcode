class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> h=new HashSet<>();
        int l=0,ml=0;
        for(int i=0;i<s.length();i++){
            while(h.contains(s.charAt(i))){
                h.remove(s.charAt(l));
                l++;
            }    
            h.add(s.charAt(i));
            ml=Math.max(ml,h.size());
        }
        return ml;
    }
}