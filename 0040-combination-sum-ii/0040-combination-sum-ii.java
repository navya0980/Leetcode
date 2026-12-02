class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
       Arrays.sort(candidates);
        List<List <Integer>> list=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        findCombSum(candidates,target,0,list,temp);
        return new ArrayList<>(list);
    }
    static void findCombSum(int[] arr,int k,int ind,List<List <Integer>> list,List<Integer> temp){
        
       if(k==0){
        list.add(new ArrayList<>(temp));
        return;
       }
       for(int i=ind;i<arr.length;i++){
        if(i>ind&&arr[i]==arr[i-1])continue;
        if(arr[i]>k)break;

        temp.add(arr[i]);
        findCombSum(arr,k-arr[i],i+1,list,temp);
        temp.removeLast();
       }

    }
}