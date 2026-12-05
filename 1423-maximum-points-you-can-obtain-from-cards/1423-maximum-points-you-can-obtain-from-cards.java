class Solution {
    public int maxScore(int[] arr, int k) {
        int maxSum=0;
        int l=0;
        while(l<k){
            maxSum+=arr[l];
            l++;
        }
        l--;
        int sum=maxSum;
        int r=arr.length-1;
        while(r>=arr.length-k){
            sum-=arr[l];
            sum+=arr[r];
            maxSum=Math.max(sum,maxSum);
            l--;r--;
        }
        return maxSum;
    }
}