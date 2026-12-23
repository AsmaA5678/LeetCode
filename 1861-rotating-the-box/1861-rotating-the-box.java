class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) {
        int n=boxGrid.length;
        int m=boxGrid[0].length;
        int col=n-1;
        int row=0;
        char[][] result=new char[m][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                result[row][col]=boxGrid[i][j];
                row++;
                if(row==m){
                    col--;
                    row=0;
                }
            }
        }
        for(int j=0;j<n;j++){
            int i=m-1;
            int free=m-1;
            while(i>=0){
                if(result[i][j]=='*'){
                    free=i-1;
                }else if(result[i][j]=='#'){
                    result[i][j]='.';
                    result[free][j]='#';
                    free--;
                }
                i--;
            }
        }
        return result;
        
    }
}