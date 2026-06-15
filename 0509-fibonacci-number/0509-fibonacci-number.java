class Solution {
    public int fib(int n) {
        int st =0,nx=1,res=0;
        if(n <= 1){
            return n;
        }
        for(int i=2;i<=n;i++){
            res = st+nx;
            st = nx;
            nx=res;
        }
        return res;        
    }
}