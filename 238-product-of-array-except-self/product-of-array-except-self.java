class Solution {
    public int[] productExceptSelf(int[] nums) {
        int arr[]=new int[nums.length];
        int p=1,z=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                z++;
                continue;
            }
            p*=nums[i];
        }
        if (z > 1) return arr;
        for(int i=0;i<nums.length;i++){
            if(z==1){
                if (nums[i] == 0) arr[i] = p;
                else arr[i] = 0;
            }
            else arr[i]=p/nums[i];
        }
        return arr;
    }
}