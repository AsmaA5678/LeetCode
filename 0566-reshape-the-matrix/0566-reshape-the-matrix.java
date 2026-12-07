class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int[][] result=new int[r][c];
        int n=mat.length;
        int m=mat[0].length;
        if(m*n!=r*c) return mat;
        int col=0;
        int row=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                result[row][col]=mat[i][j];
                col++;
                if(col==c){
                    col=0;
                    row++;
                }   
            }
        }
        return result;
    }
}