// 0 ms | 42.7 MB
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        int left=0,right=matrix[0].length-1,top=0,bottom=matrix.length-1,i;
        while(left<=right && top<=bottom){
            for(i=left;i<=right;i++)
                list.add(matrix[top][i]);
            top++;
            for(i=top;i<=bottom;i++)
            list.add(matrix[i][right]);
            right--;
            if(top<=bottom){
                for(i=right;i>=left;i--)
            list.add(matrix[bottom][i]);
            bottom--;
            }
            if(left<=right){
                for(i=bottom;i>=top;i--)
            list.add(matrix[i][left]);
            left++;
            }
            
        }
        return list;
    }
}