class Solution {
    public boolean check(int[] nums) {
        int rotations = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>nums[(i+1)%nums.length]){
                rotations++;
            }
        }
        return rotations>1?false:true;
    }
}