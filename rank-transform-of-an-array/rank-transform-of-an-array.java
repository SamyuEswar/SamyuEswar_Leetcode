class Solution {
    public int[] arrayRankTransform(int[] arr) {
        Set<Integer> s = new HashSet<>();
        for (int i : arr) {
            s.add(i);
        }
        int[] b=new int[s.size()];
        int j=0;
        for(int i:s){
            b[j++]=i;
        }
        Arrays.sort(b);
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int i:b){
            h.put(i,h.size()+1);
        }
        for(int i=0;i<arr.length;i++){
            arr[i]=h.get(arr[i]);
        }
        return arr;
    }
}