class Solution {
    public int countMagicalPairs(String s) {
        int ans=0,n=s.length();
        // for(inti=0;i<n;i++){
        //     for(int j=i;j<n;j++){
        //         for(int k=j+1;k<n;k++){
        //             String a=s.substring(i,j+1);
        //             String b=s.substring(j,k+1);
        //             // Count distinct characters
        //             // Compare both counts
        //             // If equal, count++;
        //         }
        //     }
        // }
        // we dont use above code because it gives tc as n^4 and use 2 hashset but we need to do it in n^2 
        for (int j = 0; j < n - 1; j++) {
            int[] leftFreq = new int[26];
            int[] count = new int[27];
            int distinct = 0;
            for (int i = j; i >= 0; i--) {
                int c = s.charAt(i) - 'a';
                if (leftFreq[c] == 0) {
                    distinct++;
                }
                leftFreq[c]++;
                count[distinct]++;
            }
            int[] rightFreq = new int[26];
            distinct = 0;
            for (int k = j + 1; k < n; k++) {
                int c = s.charAt(k) - 'a';
                if (rightFreq[c] == 0) {
                    distinct++;
                }
                rightFreq[c]++;
                ans += count[distinct];
            }
        }
        return ans;
    }
}