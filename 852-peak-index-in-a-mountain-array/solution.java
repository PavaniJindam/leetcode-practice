// 0 ms | 79.8 MB
class Solution {
    public int peakIndexInMountainArray(int[] nums) {
        int left=0,right=nums.length-1,mid;
        while(left<right){
            mid=left+(right-left)/2;
            if(nums[mid-1]<nums[mid] && nums[mid]>nums[mid+1]){
                return  mid;
            }
            else if(nums[mid]<nums[mid+1]){
                left=mid+1;
            }
            else{
                right=mid;
            }
        }
        return left;
    }
}