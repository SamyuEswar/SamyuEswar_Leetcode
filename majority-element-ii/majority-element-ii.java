class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> a=new ArrayList<>();
        HashMap<Integer,Integer> h= new HashMap<>();
        int n=nums.length/3;
        for(int i=0;i<nums.length;i++){
            h.put(nums[i],h.getOrDefault(nums[i],0)+1);
        }
        for(int i:h.keySet()){
            if(h.get(i)>n) a.add(i);
        }
        return a;
    }
}