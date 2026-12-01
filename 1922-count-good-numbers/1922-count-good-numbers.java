class Solution {
    static int mod=100000007;
    public int countGoodNumbers(long n) {
        long even=(n+1)/2;
        long odd=n/2;
        return ((int)Math.pow(5,even))* ((int)Math.pow(4,odd))%mod;
    }
}