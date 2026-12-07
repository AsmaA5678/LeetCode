class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int n=mat.length;
        int m=mat[0].length;
        int[] result=new int[n*m];
        int diagonal=0;
        int c=0;
        for(int k=0;k<n;k++){
            int i=k;
            int j=0;
            int start=c;
            while(i>=0 && j<m){
                result[c]=mat[i][j];
                i--;
                j++;
                c++;
            }
            if(diagonal%2==1){
                reverse(result,start,c-1);
            }
            diagonal++;
        }
        for(int k=1;k<m;k++){
            int j=k;
            int i=n-1;
            int start=c;
            while(i>=0 && j<m){
                result[c]=mat[i][j];
                i--;
                j++;
                c++;
            }
            if(diagonal%2==1){
                reverse(result,start,c-1);
            }
            diagonal++;
        }
        return result;
    }
    public void reverse(int[] result,int start,int c){
        while(start<c){
            int temp=result[start];
            result[start]=result[c];
            result[c]=temp;
            start++;
            c--;
        }
    }
}