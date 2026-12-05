class Solution {
    public boolean canJump(int[] nums) {
        if(nums.length==1)return true;
        int maxIndex=0;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==0&&maxIndex<=i)return false;
            int val=nums[i];if(nums[i]!=0)val+=i;
            maxIndex=Math.max(maxIndex,val);
        }
        return maxIndex>=nums.length-1;
    }
}