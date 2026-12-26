class Solution {
    public int maxSubArray(int[] nums) {
        Deque<Integer> s=new ArrayDeque<>();
        int max=Integer.MIN_VALUE,t=0;
        s.push(0);
        for(int i=0;i<nums.length;i++){
            t+=nums[i];
            int p=s.peek();
            max=Math.max(max,t-p);
            if(!s.isEmpty() && p>=t){
                s.pop();
                s.push(t);
            }
        }
        return max;
    }
}