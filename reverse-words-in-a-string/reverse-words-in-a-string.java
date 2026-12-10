class Solution {
    public String reverseWords(String s) {
        StringBuilder sb=new StringBuilder();
        String[] w=s.trim().split("\\s+");
        for(int i=w.length-1;i>=0;i--){
            sb.append(w[i]);
            if(i!=0) sb.append(" ");
        }
        return sb.toString();
    }
}