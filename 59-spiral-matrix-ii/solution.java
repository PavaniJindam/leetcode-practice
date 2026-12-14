// 0 ms | 42.5 MB
class Solution {
    public int[][] generateMatrix(int n) {
     int c=1,left=0,right=n-1,top=0,bottom=n-1,i;
        //List<Integer> list = new ArrayList<>();
        int matrix[][]=new int[n][n];
        while(left<=right && top<=bottom){
            for(i=left;i<=right;i++)
                matrix[top][i]=c++;
            top++;
            for(i=top;i<=bottom;i++)
            matrix[i][right]=c++;
            right--;
            if(top<=bottom){
                for(i=right;i>=left;i--)
                matrix[bottom][i]=c++;
                bottom--;
            }
            if(left<=right){
                for(i=bottom;i>=top;i--)
                matrix[i][left]=c++;
                left++;
            }
            
        }
        return matrix;
    }
}