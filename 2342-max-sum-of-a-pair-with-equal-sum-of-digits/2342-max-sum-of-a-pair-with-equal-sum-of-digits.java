class Solution {
    public int maximumSum(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int maxSum=-1;
        for(int i=0;i<nums.length;i++){
            int sumD=sumDigit(nums[i]);
            if (map.containsKey(sumD)){
                maxSum=Math.max(nums[i]+map.get(sumD),maxSum);
                map.put(sumD,Math.max(nums[i],map.get(sumD)));
            }else{
                map.put(sumD,nums[i]);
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