// 1 ms | 93.9 MB
class Solution {
    public int maxProfit(int[] nums) {
        int left=0,right=nums.length-1,profit,maxprofit=0,min=Integer.MAX_VALUE,index;
        // while(left<right){
        //     if(nums[left]>nums[left+1]){
        //         left++;
        //     }
        //     if(nums[right-1]>nums[right]){
        //         right--;
        //     }
        //     //max=right-left;
        //     if(max<(right-left))
        //     max=right-left;
        // }
        // return max;

        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]<min){
        //         min=nums[i];
        //         left=i;
        //     }
            
        // }
        // for(int i=left;i<nums.length;i++){
        //     if(nums[i]>max){
        //         max=nums[i];
        //         right=i;
        //     }
        // }
        // if(left<right){
        //     int best=right-left;
        //     return best;
        // }
        // else{
        //     return 0;
        // }

        for(int i=0;i<nums.length;i++){
            if(min>nums[i])
            min=nums[i];
            profit=nums[i]-min;
            maxprofit=Math.max(maxprofit,profit);
        }
        return maxprofit;
    }
}