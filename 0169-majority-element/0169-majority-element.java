class Solution {
    public int majorityElement(int[] nums) {
        
        int num=nums[0];
        int c=1;
        for(int i=1;i<nums.length;i++){
            if(c==0){
                num=nums[i];
            }
           if(nums[i]==num){
            c++;
           }else{
           
            c--;
           }
          
        }
        return num;
    }
}