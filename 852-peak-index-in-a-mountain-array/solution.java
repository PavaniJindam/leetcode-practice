// 0 ms | 80.3 MB
class Solution {
    public int peakIndexInMountainArray(int[] nums) {
        int left=0,right=nums.length-1,mid;
        while(left<right){
            mid=left+(right-left)/2;
            // if(arr[mid]<arr[mid-1]){
            //     return mid-1;
            // }
            // else if(arr[mid]>arr[mid+1]){
            //     return mid;
            // }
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
// 0 15 8 6 3 2 1 0
// 1 3 4 6 8 9 17 2