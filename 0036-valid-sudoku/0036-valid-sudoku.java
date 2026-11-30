class Solution {
    public boolean isValidSudoku(char[][] board) {
        int m=board.length;
        int n=board[0].length;
        for(int i=0;i<m;i++){
            Set<Character> setRaws=new HashSet<>();
            for(int j=0;j<n;j++){
                if(board[i][j]!='.' && !setRaws.add(board[i][j])){
                    return false;
                }
            }
        }
        for(int j=0;j<n;j++){
            Set<Character> setCols=new HashSet<>();
            for(int i=0;i<m;i++){
                if(board[i][j]!='.' && !setCols.add(board[i][j])){
                    return false;
                }
            }       
        }
        for(int i=0;i<m;i+=3){
            for(int j=0;j<n;j+=3){
                Set<Character> setCube=new HashSet<>();
                for(int row=i;row<i+3;row++){
                    for(int col=j;col<j+3;col++){
                        if(board[row][col]!='.' && !setCube.add(board[row][col])){
                            return false;
                        }
                    }
                }
            }
        }
        return true;

    }
}