class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int[] ans=new int[n];
        int[] pos=new int[n/2];
        int[] neg=new int[n/2];
        int i=0,j=0;
        for(int k:nums){
            if(k<0){
                neg[j++]=k;
            }else{
                pos[i++]=k;
            }
        }
        for(int in=0;in<n/2;in++){
            ans[2*in]=pos[in];
            ans[(2*in)+1]=neg[in];
        }
        return ans;
    }
}