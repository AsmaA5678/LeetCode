class Solution {
    public int[][] diagonalSort(int[][] mat) {
        int n=mat.length;
        int m=mat[0].length;
        for(int i=0;i<n;i++){
            int row=i;
            int col=0;
            PriorityQueue<Integer> current=new PriorityQueue<>();
            while(col<m && row<n){
                current.offer(mat[row][col]);
                row++;
                col++;
            }
            row=i;
            col=0;
            while(col<m && row<n){
                mat[row][col]=current.poll();
                row++;
                col++;
            }
        }
        for(int j=1;j<m;j++){
            int row=0;
            int col=j;
            PriorityQueue<Integer> current=new PriorityQueue<>();
            while(col<m && row<n){
                current.offer(mat[row][col]);
                row++;
                col++;
            }
            row=0;
            col=j;
            while(col<m && row<n){
                mat[row][col]=current.poll();
                row++;
                col++;
            }
        }
        return mat;
    }
}