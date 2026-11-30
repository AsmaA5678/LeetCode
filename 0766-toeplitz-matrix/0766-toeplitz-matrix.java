class Solution {
    public boolean isToeplitzMatrix(int[][] mat) {

        for(int j=0;j<mat[0].length;j++){
            int row=0;
            int col=j;
            while(row<mat.length-1 && col<mat[0].length-1){
                if(mat[row][col]!=mat[row+1][col+1]){
                    return false;
                }
                row++;
                col++;
            }
        }
        for(int i=1;i<mat.length;i++){
            int row=i;
            int col=0;
            while(row<mat.length-1 && col<mat[0].length-1){
                if(mat[row][col]!=mat[row+1][col+1]){
                    return false;
                }
                row++;
                col++;
            }
        }
        return true;
        
    }
}