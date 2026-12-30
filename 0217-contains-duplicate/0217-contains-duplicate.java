class Solution {
    public boolean containsDuplicate(int[] nums) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int n:nums){
            int val=map.getOrDefault(n,0);
            val+=1;
            if(val==2)return true;
            map.put(n,val);
        }
        return false;
    }
}