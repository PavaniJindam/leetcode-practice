// 0 ms | 43.3 MB
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length,n=matrix[0].length;
        int front=0,rear=m*n-1,mid;
        while(front<=rear){
            mid=front+(rear-front)/2;
            if(matrix[mid/n][mid%n]==target)
            return true;
            else if(matrix[mid/n][mid%n]>target)
            rear=mid-1;
            else
            front=mid+1;
        }
        return false;
    }
}