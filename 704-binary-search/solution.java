// 0 ms | 47.8 MB
class Solution {
    public int searching(int [] nums, int left, int right,int target){
        //int mid=(left+right)/2;
        int mid = left + (right - left) / 2;
        if(nums[mid]==target)
        return mid;
        else if(target<nums[mid] && mid!=left)
        return searching(nums,left,mid-1,target);
        else if(target>nums[mid] && mid!=right)
        return searching(nums,mid+1,right,target);
        else
        return -1;
        }
        
    public int search(int[] nums, int target) {
        
        int left=0,right=nums.length-1;
        return searching(nums,left,right,target);
        
        // int mid=(left+right)/2;
        // if(nums[mid]==target)
        // return mid;
        // else if(target<nums[mid])
        // searching(nums,left,mid-1);
        // else if(target>nums[mid])
        // searching(nums,mid+1,right);
        // else
        // return -1;

    }
}