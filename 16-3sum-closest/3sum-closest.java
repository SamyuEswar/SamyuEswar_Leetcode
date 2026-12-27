class Solution {
    public int threeSumClosest(int[] nums, int t) {
        int s=0,close=nums[0]+nums[1]+nums[2];
        for(int i=0;i<nums.length-2;i++){
            for(int j=i+1;j<nums.length-1;j++){
                for(int k=j+1;k<nums.length;k++){
                    s=nums[i]+nums[j]+nums[k];
                    if(Math.abs(s-t)<Math.abs(close-t)) close=s;
                }
            }
        }
        return close;
        
    }
}