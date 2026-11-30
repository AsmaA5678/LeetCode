class Solution {
    public void gameOfLife(int[][] board) {
        int m=board.length;
        int n=board[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int count =count(board,i,j);
                if((board[i][j]==1) && (count<2 || count>3)){
                    board[i][j]=-1;
                }else if((board[i][j]==0) && (count==3)){
                    board[i][j]=2;
                }

            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if((board[i][j]==-1) ){
                    board[i][j]=0;
                }else if((board[i][j]==2)){
                    board[i][j]=1;
                }
            }
        }

    }
    public int count(int[][] board,int row,int col){
        int m=board.length;
        int n=board[0].length;
        int count=0;
        for(int i=row-1;i<=row+1;i++){
            for(int j=col-1;j<=col+1;j++){
                if(i>=m || i<0 || j<0 || j>=n ||(i==row && j==col) ){
                    continue;
                }
                if(board[i][j]==1 || board[i][j]==-1){
                    count++;
                }
            }
        }
        return count;
    }
}