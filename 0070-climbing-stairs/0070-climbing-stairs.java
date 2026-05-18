class Solution {
    public int climbStairs(int n) {
        int s0=0,s1=1,s2=0;
        int i;
        for(i=0;i<n;i++){
            s2=s0+s1;
            s0=s1;
            s1=s2;
        }
        return s2;
    }
}