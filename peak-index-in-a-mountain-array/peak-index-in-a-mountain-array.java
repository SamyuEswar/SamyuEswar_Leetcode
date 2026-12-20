class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        for(int i=1;i<arr.length;i++){
            if(arr[i]>arr[i-1]) continue;
            else return i-1;
        }
        return 0;
    }
}