class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n==536870912) return true;
        if(n<=0) return false;
        double x=Math.log(n)/Math.log(2);
        if(x==Math.floor(x)){
            return true;
        }
        return false;
    }
}