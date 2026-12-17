// 2 ms | 46.5 MB
class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int left=0,right=intervals.length,a=0;
        int res[][]=new int[intervals.length+1][2];
        while(left<right && intervals[left][1]<newInterval[0]){
                res[a][0]=intervals[left][0];
                res[a][1]=intervals[left][1];
               left++;
               a++;
            }
        while(left<right && intervals[left][0]<=newInterval[1]){
                newInterval[0]=Math.min(intervals[left][0],newInterval[0]);
                newInterval[1]=Math.max(intervals[left][1],newInterval[1]);
            left++;
        }
        res[a][0]=newInterval[0];
        res[a][1]=newInterval[1];
        a++;
        while(left<right){
            res[a][0]=intervals[left][0];
            res[a][1]=intervals[left][1];
            left++;
            a++;
        }
        return Arrays.copyOf(res, a);
    }
}