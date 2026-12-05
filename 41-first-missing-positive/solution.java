// 69 ms | 119 MB
class Solution {
    public int firstMissingPositive(int[] nums) {
        int noone=0;
        for(int i=0;i<nums.length;i++){
        if(nums[i]>0){
            if(nums[i]>1)
            noone++;
        }}
        if(noone==nums.length)
        return 1;
        // else{
        // int min=nums[0];
        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]>0){
        //         if(nums[i]<min)
        //         min=nums[i];
        //     }
        // }


        // return min;
        // }

        int copy[]= Arrays.stream(nums).filter(n -> n > 0).distinct().sorted().toArray();
        for(int i=0;i<copy.length;i++){
            if(copy[i]<0)
            copy[i]=0;
            else
            break;
        }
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