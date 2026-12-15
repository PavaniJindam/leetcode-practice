// 0 ms | 43.2 MB
class Solution {
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        int left=0,bottom=n-1,right=n-1,i,a=0,b=0;
        int arr[][]=new int[n][n];
        for(i=0;i<n;i++){
            for(int j=0;j<n;j++)
            arr[i][j]=matrix[i][j];
        }        
        while(left<=right){
            b=0;
            for(i=bottom;i>=0;i--){
                matrix[a][b]=arr[i][left];
                b++;
            }
            a++;
            left++;
        }
        
    }
}