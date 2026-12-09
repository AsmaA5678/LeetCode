class Solution {
    public boolean canReorderDoubled(int[] arr) {
        HashMap<Integer,Integer> count=new HashMap<>();
        for(int num:arr){
            count.put(num,count.getOrDefault(num,0)+1);
        }
        Integer[] nums=count.keySet().toArray(new Integer[0]);
        Arrays.sort(nums,(a,b)->Integer.compare(Math.abs(a),Math.abs(b)));
        for(int num:nums){
            int remaining=count.get(num);
            if(num==0){
                if(remaining%2!=0) return false;
            }
            int doubleCount=count.getOrDefault(num*2,0);
            if(remaining>doubleCount) return false;
            count.put(num*2,doubleCount-remaining);
        }
        return true;
    }
}