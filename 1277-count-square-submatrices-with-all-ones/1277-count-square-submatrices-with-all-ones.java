class Solution {
    public int countSquares(int[][] matrix) {
        for(int i=1;i<matrix.length;i++){
            for(int j=1;j<matrix[0].length;j++){
                if(matrix[i][j]!=0){
                    int min1=Math.min(matrix[i-1][j-1],matrix[i-1][j]);
                    int min=Math.min(min1,matrix[i][j-1]);
                    matrix[i][j]=1+min;
                }
                
            }
        }
        int count=0;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                    count+=matrix[i][j];
                         
            }
        }
        return count;
    }
}