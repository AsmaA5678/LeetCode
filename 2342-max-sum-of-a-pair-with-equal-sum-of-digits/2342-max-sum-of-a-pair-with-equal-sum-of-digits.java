class Solution {
    public int maximumSum(int[] nums) {
        int[] digits=new int[82];
        int maxSum=-1;
        for(int num:nums){
            int sumD=sumDigit(num);
            if(digits[sumD]==0){
                digits[sumD]=num;
            }else{
                maxSum=Math.max(maxSum,num+digits[sumD]);
                digits[sumD]=Math.max(digits[sumD],num);
            }  
        }   
        return maxSum;    
    }
    public int sumDigit(int i){
        int sum=0;
        while(i>0){
            sum+=i%10;
            i/=10;
        }
        return sum;
    }
}