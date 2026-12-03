class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
       List<List<Integer>> list=new ArrayList<>();
       List<Integer> temp=new ArrayList<>() ;
       Arrays.sort(nums);
       findSum(nums,list,temp,0);
       
       return list;
    }
    static void findSum(int[] arr,List<List<Integer>> list,List<Integer> temp,int i){
      
            list.add(new ArrayList<>(temp));
            
        
        for(int k=i;k<arr.length;k++){
            if(k>i&&arr[k]==arr[k-1])continue;
              temp.add(arr[k]);
        findSum(arr,list,temp,k+1);
        temp.removeLast();
        
        }
        
    }
}