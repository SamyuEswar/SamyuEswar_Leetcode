class Solution {
    public long findPermutationDifference(String s, String t) {
        char[] tarr=t.toCharArray();
        int[] last=new int[26];
        long total=0;
        for(int i=0;i<s.length();i++){
            int idx=s.charAt(i)-'a';
            for(int j=last[idx];j<tarr.length;j++){
                if(s.charAt(i)==tarr[j]){
                    total+=Math.abs(i-j);
                    tarr[j]='#';
                    last[idx]=j+1;
                    break;
                }
            }
        }
        return total;
    }
}