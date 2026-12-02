class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List <Integer>> list=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        findCombSum(candidates,target,0,list,temp);
        return list;
    }
    static void findCombSum(int[] arr,int k,int i,List<List <Integer>> list,List<Integer> temp){
        
        if(i>=arr.length){
           
            if(k==0){
                
                list.add(new ArrayList<>(temp));
                
            }
            return;
        }
        
        if(k>=arr[i]){
             temp.add(arr[i]);
        findCombSum(arr,k-arr[i],i,list,temp);
        temp.removeLast();
        }
        
        findCombSum(arr,k,i+1,list,temp);

    }
}