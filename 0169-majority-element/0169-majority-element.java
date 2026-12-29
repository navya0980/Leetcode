class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        int num=nums[0];
        int c=1;
        for(int i=1;i<nums.length;i++){
           if(nums[i]==num){
            c++;
           }else{
            num=nums[i];
            c=1;
           }
           if(c>nums.length/2)return nums[i];
        }
        return num;
    }
}