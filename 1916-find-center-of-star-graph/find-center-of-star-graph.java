class Solution {
    public int findCenter(int[][] e) {
        int a=e[0][0],b=e[0][1],c=e[1][0],d=e[1][1];
        if(a==c) return a;
        else if(a==d) return a;
        else return b;
    }
}