class Solution {
    public int[] arrayChange(int[] nums, int[][] o) {
        Map<Integer,Integer>  m=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            m.put(nums[i],i);
        }
        for(int i=0;i<o.length;i++){
            int index=m.get(o[i][0]);
            nums[index]=o[i][1];
            m.remove(o[i][0]);
            m.put(o[i][1],index);
        }
        return nums;
    }
}