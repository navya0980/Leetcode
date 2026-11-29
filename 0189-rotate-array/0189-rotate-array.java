class Solution {
    public void rotate(int[] nums, int k) {

        int n=nums.length;
        k=k%n;
        int d[]=new int[n];
        for(int i=n-k;i<n;i++){
            d[i-(n-k)]=nums[i];
        }
        for(int i=0;i<n-k;i++){
            d[i+k]=nums[i];
        }
        for(int i=0;i<n;i++){
            nums[i]=d[i];
        }  
    }
}