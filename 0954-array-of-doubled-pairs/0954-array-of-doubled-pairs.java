class Solution {
    public boolean canReorderDoubled(int[] arr) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        Integer[] keys=map.keySet().toArray(new Integer[0]);
        Arrays.sort(keys,(a,b)->Integer.compare(Math.abs(a),Math.abs(b)));
        for(int num:keys){
            if(map.get(num)==0) continue;
            if(map.containsKey(num*2)){
                if(map.get(num*2)<=0){
                    return false;
                }else{
                    if(map.get(num*2)-map.get(num)<0) return false;
                    map.put(num*2,map.get(num*2)-map.get(num));
                }
            }else{
                return false;
            }
        }
        return true;
    }
}