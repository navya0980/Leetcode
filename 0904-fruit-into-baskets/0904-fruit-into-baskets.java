class Solution {
    public int totalFruit(int[] fruits) {
        int l=0,r=0;
        Map<Integer,Integer> map=new HashMap<>();
        int maxLen=0;
        while(r<fruits.length){
            int val=map.getOrDefault(fruits[r],0);
            map.put(fruits[r],++val);
            while(map.size()>2){
                map.put(fruits[l],map.get(fruits[l])-1);
                if(map.get(fruits[l])==0)map.remove(fruits[l]);
                l++;
            }
            if(map.size()<=2){
                maxLen=Math.max(maxLen,r-l+1);
            }
            r++;
        }
        return maxLen;
    }
}