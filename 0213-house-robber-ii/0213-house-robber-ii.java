class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        int ans=0;
        int prev2=nums[0];
        int prev=Math.max(nums[0],nums[1]);
        for(int i=2;i<n-1;i++){
            int temp=Math.max(prev2+nums[i],prev);
            prev2=prev;
            prev=temp;
        }
        ans=prev;
        prev2=nums[1];
        if(n>2){
            prev=Math.max(prev2,nums[2]);
        }
        for(int i=3;i<n;i++){
            int temp=Math.max(prev2+nums[i],prev);
            prev2=prev;
            prev=temp;
        }
        return Math.max(prev,ans);
    }
}