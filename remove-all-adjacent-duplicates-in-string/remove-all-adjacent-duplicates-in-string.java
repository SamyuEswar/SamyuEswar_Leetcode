class Solution {
    public String removeDuplicates(String s) {
        StringBuilder a=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(a.length()>0 && a.charAt(a.length()-1)==c){
                a.deleteCharAt(a.length()-1);
            }
            else{
                a.append(c);
            }
        }
        return a.toString();
    }
}