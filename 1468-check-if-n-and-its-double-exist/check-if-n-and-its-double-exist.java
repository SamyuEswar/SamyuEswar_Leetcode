class Solution {
    public boolean checkIfExist(int[] arr) {
        // Map<Integer,Integer> m=new HashMap<>();
        // for(int i=0;i<arr.length;i++){
        //     if(m.containsKey(arr[i]*2) || m.containsKey(arr[i]/2) ) return true;
        //     else{
        //         m.put(arr[i],arr[i]*2);
        //     }
        // }
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]*2 ==arr[j] || arr[i]==arr[j]*2) return true;
            }
        }
        return false;
    }
}