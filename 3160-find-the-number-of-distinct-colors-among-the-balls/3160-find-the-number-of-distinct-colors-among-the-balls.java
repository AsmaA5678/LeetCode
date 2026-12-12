class Solution {
    public int[] queryResults(int limit, int[][] queries) {
        int[] result=new int[queries.length];
        HashMap<Integer,Integer> map=new HashMap<>();
        HashMap<Integer,Integer> colors=new HashMap<>();
        for(int i=0;i<queries.length;i++){
            if(colors.containsKey(map.get(queries[i][0]))){
                colors.put(map.get(queries[i][0]),colors.get(map.get(queries[i][0]))-1);
                if(colors.get(map.get(queries[i][0]))==0)colors.remove(map.get(queries[i][0]));
            }
            map.put(queries[i][0],queries[i][1]);
            colors.put(queries[i][1],colors.getOrDefault(queries[i][1],0)+1);
            result[i]=colors.size();
        }
        return result;
        
    }
}