class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
       Set<List<Integer>> list=new HashSet<>();
       List<Integer> temp=new ArrayList<>() ;
       Arrays.sort(nums);
       findSum(nums,list,temp,0);
       
       return new ArrayList<>(list);
    }
    static void findSum(int[] arr,Set<List<Integer>> list,List<Integer> temp,int i){
        if(i>=arr.length){
            list.add(new ArrayList<>(temp));
            return;
        }
        temp.add(arr[i]);
        findSum(arr,list,temp,i+1);
        temp.removeLast();
        findSum(arr,list,temp,i+1);
    }
}