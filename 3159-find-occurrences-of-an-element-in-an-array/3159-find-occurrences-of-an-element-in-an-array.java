class Solution {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int count=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==x){
                map.put(count,i);
                count++;
            }
        }
        int[] result=new int[queries.length];
        for(int i=0;i<queries.length;i++){
            if(map.containsKey(queries[i])){
                result[i]=map.get(queries[i]);
            }else{
                result[i]=-1;
            }
        }
        return result;
        
    }
}