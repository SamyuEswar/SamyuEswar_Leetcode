class Solution {
    public String intToRoman(int num) {
        int[] nu={1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] c={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"}; 
        StringBuilder s=new StringBuilder();
        for(int i=0;i<nu.length;i++){
            int a=nu[i];
            while(num>=a){
                s.append(c[i]);
                num-=a;
            }
        }
        return s.toString();
    }
}