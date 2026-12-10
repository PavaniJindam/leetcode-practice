// 1 ms | 93.9 MB
class Solution {
    public int maxProfit(int[] nums) {
        int profit,maxprofit=0,min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(min>nums[i])
            min=nums[i];
            profit=nums[i]-min;
            maxprofit=Math.max(maxprofit,profit);
        }
        return maxprofit;
    }
}