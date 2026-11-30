class Solution {
    public int majorityElement(int[] nums) {
        int el=0;
        int count=0;
        for(int n:nums){
            if(count==0){
                el=n;
            }
            if(el==n){
                count++;
            }else{
                count--;
            }
        }
        return el;
    }
}