// 0 ms | 43.4 MB
class Solution {
//     public int min;
// public int searching(int[] nums,int left,int right) {
//     // if(left > right)
//     // return -1;
//     //      int mid = left + (right - left) / 2;
//     //     if(nums[mid]<min){
//     //         min=nums[mid];

//     //     if(nums[left] <= nums[mid] && min>nums[left]){
//     //         min=nums[left]; 
//     //         return searching(nums,left,mid-1);
//     //     }
//     //     else{
//     //     min=nums[mid+1];
//     //     return searching(nums,mid+1,right);}
//     //     }
//     //     return min;

//     // int mid = left + (right - left) / 2;
//     // if(nums[mid]>nums[mid+1]){
//     //     min=nums[mid+1];
//     // }
//     // else{
//     //         if(nums[left] <= nums[mid] ){
//     //         min=nums[left]; }
//     //         else if(nums[mid+1]<=nums[right]){
//     //             min=nums[mid+1];
//     //         }
//     //         return searching(nums,left,mid-1);
//     //     }
//     //     return min;
//     int mid = left + (right - left) / 2;
//     min=nums[left];
//     if(min>=nums[left])
//     return min;

//     else if(nums[mid]>nums[right]){
//         return searching(nums,mid+1,right);
//     }
//     else{
//         return searching(nums,left,mid);
//     }
//     //return min;
//     //min=nums[mid+1];


//     } 

         

    public int findMin(int[] nums) {
        int left=0,right=nums.length-1;
        //return searching(nums,left,right);
        while(left<right){
            int mid = left + (right - left) / 2;
    if(nums[mid]>nums[right]){
        left=mid+1;
    }
    else{
        right=mid;
    }
        }
        return nums[left];
    }
}