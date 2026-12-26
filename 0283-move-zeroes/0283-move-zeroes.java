class Solution {
    public void moveZeroes(int[] nums) {
        int idx = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                nums[idx++] = nums[i];
                // int temp = nums[idx];
                // nums[idx] = nums[i];
                // nums[i] = temp;
                // idx++;
            }
        }
        for(int i=idx;i<nums.length;i++) nums[i] = 0;
    }
}