class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        int[] arr={1,2,3,4,5,6,7,8,9};
        List<List<Integer>> list=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        find(arr,k,n,list,temp,0);
        return list;
    }
    static void find(int[] arr,int k,int n,List<List<Integer>> list,List<Integer> temp,int i){
        if(k==0&&n==0){
                list.add(new ArrayList<>(temp));
            }
        if(i>=arr.length||k==0){
           
            return;
        }
        temp.add(arr[i]);
        find(arr,k-1,n-arr[i],list,temp,i+1);
        temp.removeLast();
        find(arr,k,n,list,temp,i+1);
    }
}