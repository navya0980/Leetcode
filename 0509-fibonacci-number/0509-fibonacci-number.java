class Solution {
    public int fib(int n) {
        if(n==0)return 0;
        int prev=1;
        int prev2=0;
        
        for(int i=2;i<=n;i++){
             int temp=prev+prev2;
             prev2=prev;
             prev=temp;
        }
        return prev;
    }
    static int find(int n,int[] dp){
        if(n<=1){
            return n;
        }
        if(dp[n]!=-1)return dp[n];

        return dp[n]=find(n-1,dp)+find(n-2,dp);

    }

}