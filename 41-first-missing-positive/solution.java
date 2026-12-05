// 57 ms | 118.9 MB
class Solution {
    public int firstMissingPositive(int[] nums) {
        int copy[]= Arrays.stream(nums).filter(n -> n > 0).distinct().sorted().toArray();
        int k=1;
            for(int i=0;i<copy.length;i++){
                if(copy[i]==k)
                k++;
                else
                break;
            }
            return k;
}
}


// class Solution {
//     public int firstMissingPositive(int[] nums) {
//         int n = nums.length;

//         for (int i = 0; i < n; i++) {
//             while (nums[i] > 0 && nums[i] <= n &&
//                    nums[nums[i] - 1] != nums[i]) {

//                 int correct = nums[i] - 1;

//                 int temp = nums[i];
//                 nums[i] = nums[correct];
//                 nums[correct] = temp;
//             }
//         }

//         for (int i = 0; i < n; i++) {
//             if (nums[i] != i + 1)
//                 return i + 1;
//         }

//         return n + 1;
//     }
// }
