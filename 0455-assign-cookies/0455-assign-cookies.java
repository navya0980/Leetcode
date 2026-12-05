class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int l=0;int r=0;
        while(l<s.length&&r<g.length){
            while(l<s.length&&s[l]<g[r]){
                l++;
            }
            if(l<s.length&&s[l]>=g[r]){
                l++;
                r++;
            }
        }
        return r;
    }
}