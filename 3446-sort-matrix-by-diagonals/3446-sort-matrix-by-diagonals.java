class Solution {
    public int[][] sortMatrix(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        for(int i=0;i<n;i++){
            int j=0;
            sort(grid,i,j);
        }
        for(int j=1;j<m;j++){
            int i=0;
            sort(grid,i,j);
        }
        return grid;
    }
    public void sort(int[][] grid,int i,int j){
        int n=grid.length;
        int m=grid[0].length;
         PriorityQueue<Integer> heap;
        if(j>i){
            heap=new PriorityQueue<>();
        }else{
            heap=new PriorityQueue<>(Comparator.reverseOrder());
        }
        int row=i;
        int col=j;
        while(row<n && col<m){
            heap.offer(grid[row][col]);
            row++;
            col++;
        }
        row=i;
        col=j;
        while(row<n && col<m){
            grid[row][col]=heap.poll();
            row++;
            col++;
        }
    }
}