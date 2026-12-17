class Solution {
    public int[] dailyTemperatures(int[] t) {
        int[] res=new int[t.length];
        Deque<Integer> s = new ArrayDeque<>();
        for(int i=0;i<t.length;i++){
            while(!s.isEmpty() && t[s.peek()]< t[i]){
                int p=s.pop();
                res[p]=i-p;
            }
            s.push(i);
        }
        return res;
    }
}