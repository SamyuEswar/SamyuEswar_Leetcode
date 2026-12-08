class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            total+=nums[i];
        }
        long rs=0,ls=0,la,ra,min=Long.MAX_VALUE;
        int index=0;
        for(int i=0;i<n;i++){
            ls+=nums[i];
            rs=total-ls;
            la=ls/(i+1);
            if(i==n-1) ra=0;
            else ra=rs/(n-i-1);
            long diff=Math.abs(la-ra);
            if(diff<min){
                min=diff;
                index=i;
            }
        }
        return index;
    }
}