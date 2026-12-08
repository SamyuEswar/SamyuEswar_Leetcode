class Solution {
    public int gcdOfOddEvenSums(int n) {
        int so=n*n;
        int se=n*(n+1);
        int g=gcd(so,se);
        return g;
    }
    public int gcd(int a,int b){
        while(b!=0){
            int t=b;
            b=a%b;
            a=t;
        }
        return a;
    }
}