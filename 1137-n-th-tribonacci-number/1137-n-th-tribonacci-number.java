class Solution {
    public int tribonacci(int n) {
        int st =0,nxt=1,thr=1,res=0;
        if(n==1||n==2){
            return 1;
        }
        for(int i=3;i<=n;i++){
            res=st+nxt+thr;
            st=nxt;
            nxt=thr;
            thr=res;
        }
        return res;
    }
}