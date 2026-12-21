class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n=matrix.length*matrix[0].length,z=0;
        int[] a=new int[n];
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                a[z++]=matrix[i][j];
            }
        }
        Arrays.sort(a);
        return a[k-1];
    }
}