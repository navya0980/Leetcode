class Solution {
    public int climbStairs(int n) {
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        return find(n,dp);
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