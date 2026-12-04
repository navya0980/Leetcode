class Solution {
    public int rob(int[] nums) {
     int n=nums.length;
     int[] dp=new int[n];
     Arrays.fill(dp,-1);
     return  findMax(nums,0,dp) ;
    }
    static int findMax(int[] nums,int i,int[] dp){
        if(i>nums.length-1){
            return 0;
        }
        if(i==nums.length-1){
            return nums[i];
        }
        if(dp[i]!=-1)return dp[i];
       
        int left=nums[i]+findMax(nums,i+2,dp);
        int right=findMax(nums,i+1,dp);
        return dp[i]=Math.max(left,right);
    }

}