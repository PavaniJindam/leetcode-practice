// 0 ms | 43.6 MB
class Solution {

public int searching(int[] nums,int left,int right, int target) {
    if(left > right)
    return -1;
         int mid = left + (right - left) / 2;
        if(nums[mid]==target)
        return mid;
        else {

        if(nums[left] <= nums[mid]){
            if(target >= nums[left] && target < nums[mid]){
            return searching(nums,left,mid-1,target);
        }
        else
        return searching(nums,mid+1,right,target);
        }
        else{
            if(target <= nums[right] && target > nums[mid])
        return searching(nums,mid+1,right,target);
        else
        return searching(nums,left,mid-1,target);
        }
        
        //else if(nums[left]>nums[mid] && mid!=right)
        }
       
        }  



    public int search(int[] nums, int target) {
        int left=0,right=nums.length-1;
        return searching(nums,left,right,target);
        //return -1;
    }
}