// 3 ms | 64.4 MB
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] answer = new int[nums.length];
        // Arrays.fill(answer, 1);
        // int left=0;
        // for(int i=0;i<nums.length && left<nums.length;i++){
        //     if(left==i){
        //         continue;
        //     }
        //     answer[left]*=nums[i];
        //     if(i==nums.length-1){
        //         i=-1;
        //         left++;
        //     }
        // }

    

        int[] p = new int[nums.length];

p[0] = nums[0];

for(int i = 1; i < nums.length; i++) {
    p[i] = p[i-1] * nums[i];
}
int[] s = new int[nums.length];

s[nums.length-1] = nums[nums.length-1];

for(int i = nums.length-2; i >= 0; i--) {
    s[i] = s[i+1] * nums[i];
}     
        for(int i=0;i<nums.length;i++){
            if(i==0){
                answer[i]=s[i+1];
            }
            else if(i==nums.length-1){
                answer[i]=p[i-1];
            }
            else
            answer[i]=p[i-1]*s[i+1];
        }
            return answer;
        
    }
}