class Solution {
    public boolean findRotation(int[][] matrix, int[][] target) {
        int n=matrix.length-1;
        int c=0;
        while(c<=3){
            for(int i=0;i<=n;i++ ){
                for( int j=i;j<=n;j++){
                    int temp=matrix[i][j];
                    matrix[i][j]=matrix[j][i];
                    matrix[j][i]=temp;
                }
            }
            for(int i=0;i<=n;i++){
                for(int j=0;j<=n/2;j++){
                    int temp=matrix[i][j];
                    matrix[i][j]=matrix[i][n-j];
                    matrix[i][n-j]=temp;
                }
            }
            if(Arrays.deepEquals(matrix, target))return true;
            c++;
        }
        
        return false;
    }
}