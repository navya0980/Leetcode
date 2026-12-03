class Solution {
    public List<List<Integer>> subsets(int[] nums) {
       List<List<Integer>> list=new ArrayList<>();
       List<Integer> temp=new ArrayList<>() ;
       findSum(nums,list,temp,0);
       return list;
    }
    static void findSum(int[] arr,List<List<Integer>> list,List<Integer> temp,int i){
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