class Solution {
    public int[] plusOne(int[] digits) {
     List<Integer> list=new ArrayList<>();
     int n=digits.length;
     int carry=1;
     int sum=0;
     for(int i=n-1;i>=0;i--){
        int k=digits[i];
        sum=k+carry;
        int el=sum%10;
        carry=sum/10;
        list.add(el);
     }  
     if(carry!=0)list.add(carry);
     int[] ans=new int[list.size()];
     for(int i=list.size()-1;i>=0;i--){
            ans[list.size()-i-1]=list.get(i);
     }
return ans;
    }
}