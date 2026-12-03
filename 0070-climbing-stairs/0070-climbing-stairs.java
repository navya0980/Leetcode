class Solution {
    public int climbStairs(int n) {
        int[] dp=new int[n+1];
        int prev=1;
        int prev2=1;
        for(int i=2;i<=n;i++){
            int temp=prev+prev2;
            prev2=prev;
            prev=temp;
        }
        
        return prev;
    }
    static int find(int n,int[] dp){
        if(n<0)return 0;
        if(n==0)return 1;
        if(dp[n]!=-1)return dp[n];
         int one=find(n-1,dp);
        int two=find(n-2,dp);
        dp[n]=one+two;
        return one+two;
    }
}