class Solution {
    public int threeSumMulti(int[] arr, int target) {
        long MOD=1_000_000_007L;
        long[] cnt=new long[101];
        for(int num:arr){
            cnt[num]++;
        }
        double result=0;
        for(int i=0;i<=100;i++){
            for(int j=i;j<=100;j++){
                int k=target-i-j;
                if(k<j || k>100) continue;
                if(k==j && j==i){
                    result+=cnt[i]*(cnt[i]-1)*(cnt[i]-2)/6;
                }else if(k==j){
                    result+=cnt[i]*(cnt[j]-1)*cnt[j]/2;
                }else if(i==j){
                    result+=cnt[i]*(cnt[i]-1)/2*cnt[k];
                }else{
                    result+=cnt[i]*cnt[j]*cnt[k];
                }
                result%=MOD;
            }
        }
        return (int)result;
    }
}