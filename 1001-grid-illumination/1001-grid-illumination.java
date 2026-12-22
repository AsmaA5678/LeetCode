class Solution {
    public int[] gridIllumination(int n, int[][] lamps, int[][] queries) {
        HashMap<Integer,Integer> rows=new HashMap<>();
        HashMap<Integer,Integer> cols=new HashMap<>();
        HashMap<Integer,Integer> downsDiag=new HashMap<>();
        HashMap<Integer,Integer> upsDiag=new HashMap<>();
        HashSet<Long> lampsOn=new HashSet<>();
        for(int[] lamp:lamps){
            int row=lamp[0];
            int col=lamp[1];
            if(!lampsOn.add((long)row*n+col)) continue;
            rows.put(row,rows.getOrDefault(row,0)+1);
            cols.put(col,cols.getOrDefault(col,0)+1);
            downsDiag.put(row-col,downsDiag.getOrDefault(row-col,0)+1);
            upsDiag.put(row+col,upsDiag.getOrDefault(row+col,0)+1);
        }
        int[] result=new int[queries.length];
        for(int i=0;i<queries.length;i++){
            int r=queries[i][0];
            int c=queries[i][1];
            if(rows.getOrDefault(r,0)>0 || cols.getOrDefault(c,0)>0 || downsDiag.getOrDefault(r-c,0)>0 || upsDiag.getOrDefault(r+c,0)>0 ){
                result[i]=1;
            }
            for(int a=r-1;a<=r+1;a++){
                for(int b=c-1;b<=c+1;b++){
                    if(a>=0 && b>=0 && a<n && b<n){
                        if(lampsOn.remove((long)a*n+b)){
                            rows.put(a,rows.getOrDefault(a,0)-1);
                            cols.put(b,cols.getOrDefault(b,0)-1);
                            downsDiag.put(a-b,downsDiag.getOrDefault(a-b,0)-1);
                            upsDiag.put(a+b,upsDiag.getOrDefault(a+b,0)-1);
                        }
                    }
                }
            }
        }
        return result;

        
    }
}