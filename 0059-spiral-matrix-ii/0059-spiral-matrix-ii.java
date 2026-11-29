class Solution {
    public int[][] generateMatrix(int n) {
        int[][] result=new int[n][n];
        int left=0;
        int right=n-1;
        int top=0;
        int bottom=n-1;
        int x=1;
        while(left<=right && top<=bottom){
            for(int j=left;j<=right;j++){
                result[top][j]=x;
                x++;
            }
            top++;
            for(int i=top;i<=bottom;i++){
                result[i][right]=x;
                x++;
            }
            right--;
            for(int j=right;j>=left;j--){
                result[bottom][j]=x;
                x++;
            }
            bottom--;
            for(int i=bottom;i>=top;i--){
                result[i][left]=x;
                x++;
            }
            left++;
        }
        return result;
    }
}