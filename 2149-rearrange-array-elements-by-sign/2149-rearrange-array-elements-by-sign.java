class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int[] pos=new int[n/2];
        int[] neg=new int[n/2];
        int i=0,j=0;
        for(int num:nums){
            if(num<0)neg[i++]=num;
            else pos[j++]=num;
        }
        
        for(int k=0;k<n/2;k++){
                nums[k*2]=pos[k];
                nums[(k*2)+1]=neg[k];
        }
        return nums;
    }
}