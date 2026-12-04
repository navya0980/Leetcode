class Solution {
    public int rob(int[] arr) {
         int n=arr.length;
        int dp[]=new int[n];
        int ans=Integer.MIN_VALUE;
        int index=-1;
        for(int i=0;i<n;i++){
            int max=arr[i];
            for(int j=i-2;j>=0;j--){
                max=Math.max(max,arr[i]+dp[j]);
            }
            dp[i]=max;
            ans=Math.max(max,ans);
            
        }
        return ans;
    }
}