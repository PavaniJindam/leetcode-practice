// 0 ms | 43.4 MB
class Solution {
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        int top=0,left=0,bottom=n-1,right=n-1,i,temp1,temp2,a=0,b=0;
        int arr[][]=new int[n][n];
        for(i=0;i<n;i++){
            for(int j=0;j<n;j++)
            arr[i][j]=matrix[i][j];
        }        
        while(left<=right && top<=bottom){
            b=0;
            for(i=bottom;i>=0;i--){
                matrix[a][b]=arr[i][left];
                b++;
            }
            top++;
            a++;
            left++;
        }
        
    }
}