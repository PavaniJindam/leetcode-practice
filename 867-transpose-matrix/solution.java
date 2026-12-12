// 1 ms | 46.3 MB
class Solution {
    public int[][] transpose(int[][] matrix) {
        // int[][] arr = new int[matrix[0].length][matrix.length];
        // int m=0,n=0;
        // for(int i=0;i<matrix.length;i++){
        //     for(int j=0;j<matrix[0].length;j++){
        //     arr[n][m]=matrix[i][j];
        //     n++;}
        //     n=0;
        // m++;
        // }
        int[][] arr = new int[matrix[0].length][matrix.length];
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
            arr[j][i]=matrix[i][j];}
        }
        return arr;
        }
        
    
}
